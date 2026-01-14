// package com.example.randommail.controller;

// import com.example.randommail.model.Mail;
// import com.example.randommail.repository.MailRepository;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;
// import org.springframework.web.multipart.MultipartFile;

// import java.util.Date;

// @RestController
// @RequestMapping("/api/voice")
// @CrossOrigin(origins = "http://localhost:3000")
// public class VoiceMailController {

//     @Autowired
//     private MailRepository mailRepository;

//     // ---------------- SEND VOICE MAIL ----------------
//     @PostMapping("/send")
//     public ResponseEntity<String> sendVoiceMail(
//             @RequestPart("mail") Mail mail,
//             @RequestPart("voice") MultipartFile voiceFile
//     ) {
//         try {
//             mail.setDate(new Date());
//             mail.setVoice(true);
//             if (voiceFile != null && !voiceFile.isEmpty()) {
//                 mail.setAttachmentName(voiceFile.getOriginalFilename());
//                 mail.setAttachmentType(voiceFile.getContentType());
//                 mail.setAttachment(voiceFile.getBytes());
//             }
//             mailRepository.save(mail);
//             return ResponseEntity.ok("Voice Mail Sent");
//         } catch (Exception e) {
//             e.printStackTrace();
//             return ResponseEntity.badRequest().body("Error sending voice mail");
//         }
//     }

//     // ---------------- PLAY VOICE MAIL ----------------
//     @GetMapping("/play/{id}")
//     public ResponseEntity<byte[]> playVoiceMail(@PathVariable String id) {
//         try {
//             Mail mail = mailRepository.findById(id).orElse(null);
//             if (mail == null || mail.getAttachment() == null) {
//                 return ResponseEntity.notFound().build();
//             }
//             return ResponseEntity.ok()
//                     .header("Content-Disposition", "inline; filename=\"" + mail.getAttachmentName() + "\"")
//                     .body(mail.getAttachment());
//         } catch (Exception e) {
//             e.printStackTrace();
//             return ResponseEntity.badRequest().build();
//         }
//     }
// }



package com.example.randommail.controller;

import com.example.randommail.model.Mail;
import com.example.randommail.repository.MailRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/voice")
@CrossOrigin(origins = "http://localhost:3000")
public class VoiceController {

    @Autowired
    private MailRepository mailRepository;

    // ---------------- SEND VOICE MAIL ----------------
    @PostMapping("/send")
    public ResponseEntity<String> sendVoiceMail(
            @RequestPart("mail") Mail mail,
            @RequestPart("voice") MultipartFile voiceFile) {

        try {
            mail.setDate(new Date());
            mail.setVoice(true); // mark as voice mail
            mail.setAttachmentName(voiceFile.getOriginalFilename());
            mail.setAttachmentType(voiceFile.getContentType());
            mail.setAttachment(voiceFile.getBytes());

            mailRepository.save(mail);
            return ResponseEntity.ok("Voice Mail Sent");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Error sending voice mail");
        }
    }

    // ---------------- VOICE INBOX ----------------
    @GetMapping("/inbox/{email}")
    public List<Mail> getVoiceInbox(@PathVariable String email) {
        List<Mail> inbox = mailRepository.findByToAndDeletedByReceiverFalseOrderByDateDesc(email);
        inbox.removeIf(mail -> mail.getDate() == null || !mail.isVoice());
        return inbox;
    }

    // ---------------- VOICE SENT ----------------
    @GetMapping("/sent/{email}")
    public List<Mail> getVoiceSent(@PathVariable String email) {
        List<Mail> sent = mailRepository.findByFromAndDeletedBySenderFalseOrderByDateDesc(email);
        sent.removeIf(mail -> mail.getDate() == null || !mail.isVoice());
        return sent;
    }

    // ---------------- DELETE ----------------
    @DeleteMapping("/delete/{id}/{folder}/{userEmail}")
    public ResponseEntity<String> deleteVoiceMail(
            @PathVariable String id,
            @PathVariable String folder,
            @PathVariable String userEmail) {

        Mail mail = mailRepository.findById(id).orElse(null);
        if (mail == null) return ResponseEntity.notFound().build();

        try {
            if ("voice-inbox".equals(folder) && mail.getTo().equals(userEmail)) {
                mail.setDeletedByReceiver(true);
            } else if ("voice-sent".equals(folder) && mail.getFrom().equals(userEmail)) {
                mail.setDeletedBySender(true);
            }
            mailRepository.save(mail);
            return ResponseEntity.ok("Voice mail deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error deleting voice mail");
        }
    }

    // ---------------- RESTORE ----------------
    @PutMapping("/restore/{id}/{userEmail}")
    public ResponseEntity<String> restoreVoiceMail(
            @PathVariable String id,
            @PathVariable String userEmail) {

        Mail mail = mailRepository.findById(id).orElse(null);
        if (mail == null) return ResponseEntity.notFound().build();

        try {
            if (mail.getTo().equals(userEmail) && mail.isDeletedByReceiver()) {
                mail.setDeletedByReceiver(false);
            } else if (mail.getFrom().equals(userEmail) && mail.isDeletedBySender()) {
                mail.setDeletedBySender(false);
            }
            mailRepository.save(mail);
            return ResponseEntity.ok("Voice mail restored successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error restoring voice mail");
        }
    }

    // ---------------- PLAY VOICE MAIL ----------------
    @GetMapping("/play/{id}")
    public ResponseEntity<?> playVoice(@PathVariable String id) {
        try {
            Mail mail = mailRepository.findById(id).orElse(null);
            if (mail == null || mail.getAttachment() == null) {
                return ResponseEntity.notFound().build();
            }
            InputStreamResource resource = new InputStreamResource(new ByteArrayInputStream(mail.getAttachment()));
            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(mail.getAttachmentType()))
                    .body(resource);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error playing voice mail");
        }
    }
}
