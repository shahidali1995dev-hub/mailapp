// package com.example.randommail.controller;

// import com.example.randommail.model.Mail;
// import com.example.randommail.repository.MailRepository;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.web.bind.annotation.*;

// import java.time.LocalDateTime;
// import java.util.List;

// @RestController
// @RequestMapping("/api/mail")
// public class MailController {

//     @Autowired
//     private MailRepository mailRepository;

//     @PostMapping("/send")
//     public Mail sendMail(@RequestBody Mail mail) {
//         mail.setTimestamp(LocalDateTime.now());
//         return mailRepository.save(mail);
//     }

//     @GetMapping("/inbox/{email}")
//     public List<Mail> getInbox(@PathVariable String email) {
//         return mailRepository.findByToOrderByTimestampDesc(email);
//     }
// }


// package com.example.randommail.controller;

// import com.example.randommail.model.Mail;
// import com.example.randommail.repository.MailRepository;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;

// import java.util.List;

// @RestController
// @RequestMapping("/api/mail")
// public class MailController {

//     @Autowired
//     private MailRepository mailRepository;

//     // Send a mail
//     @PostMapping("/send")
//     public ResponseEntity<String> sendMail(@RequestBody Mail mail) {
//         try {
//             mailRepository.save(mail);
//             return ResponseEntity.ok("Mail sent successfully");
//         } catch (Exception e) {
//             return ResponseEntity.status(500).body("Error sending mail: " + e.getMessage());
//         }
//     }

//     // Fetch inbox of a user
//     @GetMapping("/inbox/{email}")
//     public ResponseEntity<List<Mail>> getInbox(@PathVariable String email) {
//         try {
//             List<Mail> inbox = mailRepository.findByTo(email);
//             return ResponseEntity.ok(inbox);
//         } catch (Exception e) {
//             return ResponseEntity.status(500).build();
//         }
//     }
// }


// package com.example.randommail.controller;

// import com.example.randommail.model.Mail;
// import com.example.randommail.repository.MailRepository;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;

// import java.util.List;

// @RestController
// @RequestMapping("/api/mail")
// public class MailController {

//     @Autowired
//     private MailRepository mailRepository;

//     // -----------------------
//     // Send a mail
//     // -----------------------
//     @PostMapping("/send")
//     public ResponseEntity<String> sendMail(@RequestBody Mail mail) {
//         try {
//             mailRepository.save(mail);
//             return ResponseEntity.ok("Mail sent successfully");
//         } catch (Exception e) {
//             return ResponseEntity.status(500).body("Error sending mail: " + e.getMessage());
//         }
//     }

//     // -----------------------
//     // Fetch inbox of a user
//     // -----------------------
//     @GetMapping("/inbox/{email}")
//     public ResponseEntity<List<Mail>> getInbox(@PathVariable String email) {
//         try {
//             List<Mail> inbox = mailRepository.findByTo(email);
//             return ResponseEntity.ok(inbox);
//         } catch (Exception e) {
//             return ResponseEntity.status(500).build();
//         }
//     }

//     // -----------------------
//     // Fetch sent mails of a user
//     // -----------------------
//     @GetMapping("/sent/{email}")
//     public ResponseEntity<List<Mail>> getSent(@PathVariable String email) {
//         try {
//             List<Mail> sent = mailRepository.findByFrom(email);
//             return ResponseEntity.ok(sent);
//         } catch (Exception e) {
//             return ResponseEntity.status(500).build();
//         }
//     }
// }


// package com.example.randommail.controller;

// import com.example.randommail.model.Mail;
// import com.example.randommail.repository.MailRepository;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.core.io.InputStreamResource;
// import org.springframework.http.HttpHeaders;
// import org.springframework.http.MediaType;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;
// import org.springframework.web.multipart.MultipartFile;

// import java.io.ByteArrayInputStream;
// import java.util.Date;
// import java.util.List;

// @RestController
// @RequestMapping("/api/mail")
// @CrossOrigin(origins = "http://localhost:3000") // allow React
// public class MailController {

//     @Autowired
//     private MailRepository mailRepository;

//     // ----------------------------------------
//     // SEND MAIL WITHOUT ATTACHMENT
//     // ----------------------------------------
//     @PostMapping("/send")
//     public String sendMail(@RequestBody Mail mail) {
//         mail.setDate(new Date());
//         mailRepository.save(mail);
//         return "Mail Sent";
//     }

//     // ----------------------------------------
//     // SEND MAIL WITH ATTACHMENT
//     // ----------------------------------------
//     @PostMapping(value = "/send-with-attachment", consumes = {"multipart/form-data"})
//     public String sendMailWithAttachment(
//             @RequestPart("mail") Mail mail,
//             @RequestPart(value = "file", required = false) MultipartFile file
//     ) {
//         try {
//             mail.setDate(new Date());

//             if (file != null) {
//                 mail.setAttachmentName(file.getOriginalFilename());
//                 mail.setAttachmentType(file.getContentType());
//                 mail.setAttachment(file.getBytes());
//             }

//             mailRepository.save(mail);
//             return "Mail Sent with Attachment";

//         } catch (Exception e) {
//             e.printStackTrace();
//             return "Error sending mail";
//         }
//     }

//     // ----------------------------------------
//     // GET INBOX (received emails)
//     // ----------------------------------------
//     @GetMapping("/inbox/{email}")
//     public List<Mail> getInbox(@PathVariable String email) {
//         return mailRepository.findByTo(email);
//     }

//     // ----------------------------------------
//     // GET SENT MAILS
//     // ----------------------------------------
//     @GetMapping("/sent/{email}")
//     public List<Mail> getSent(@PathVariable String email) {
//         return mailRepository.findByFrom(email);
//     }

//     // ----------------------------------------
//     // DOWNLOAD ATTACHMENT
//     // ----------------------------------------
//     @GetMapping("/attachment/{id}")
//     public ResponseEntity<?> downloadAttachment(@PathVariable String id) {
//         try {
//             Mail mail = mailRepository.findById(id).orElse(null);

//             if (mail == null || mail.getAttachment() == null)
//                 return ResponseEntity.notFound().build();

//             InputStreamResource resource =
//                     new InputStreamResource(new ByteArrayInputStream(mail.getAttachment()));

//             return ResponseEntity.ok()
//                     .header("X-Filename", mail.getAttachmentName())
//                     .contentType(MediaType.parseMediaType(mail.getAttachmentType()))
//                     .body(resource);

//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error downloading file");
//         }
//     }
// }

// package com.example.randommail.controller;

// import com.example.randommail.model.Mail;
// import com.example.randommail.repository.MailRepository;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.core.io.InputStreamResource;
// import org.springframework.http.MediaType;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;
// import org.springframework.web.multipart.MultipartFile;

// import java.io.ByteArrayInputStream;
// import java.util.Date;
// import java.util.List;

// @RestController
// @RequestMapping("/api/mail")
// @CrossOrigin(origins = "http://localhost:3000")
// public class MailController {

//     @Autowired
//     private MailRepository mailRepository;

//     // -----------------------
//     // SEND MAIL WITHOUT ATTACHMENT
//     // -----------------------
//     @PostMapping("/send")
//     public String sendMail(@RequestBody Mail mail) {
//         mail.setDate(new Date());
//         mailRepository.save(mail);
//         return "Mail Sent";
//     }

//     // -----------------------
//     // SEND MAIL WITH ATTACHMENT
//     // -----------------------
//     @PostMapping(value = "/send-with-attachment", consumes = {"multipart/form-data"})
//     public String sendMailWithAttachment(
//             @RequestPart("mail") Mail mail,
//             @RequestPart(value = "file", required = false) MultipartFile file
//     ) {
//         try {
//             mail.setDate(new Date());

//             if (file != null) {
//                 mail.setAttachmentName(file.getOriginalFilename());
//                 mail.setAttachmentType(file.getContentType());
//                 mail.setAttachment(file.getBytes());
//             }

//             mailRepository.save(mail);
//             return "Mail Sent with Attachment";

//         } catch (Exception e) {
//             e.printStackTrace();
//             return "Error sending mail";
//         }
//     }

//     // -----------------------
//     // GET INBOX (latest first)
//     // -----------------------
//     @GetMapping("/inbox/{email}")
//     public List<Mail> getInbox(@PathVariable String email) {
//         return mailRepository.findByToOrderByDateDesc(email);
//     }

//     // -----------------------
//     // GET SENT MAILS (latest first)
//     // -----------------------
//     @GetMapping("/sent/{email}")
//     public List<Mail> getSent(@PathVariable String email) {
//         return mailRepository.findByFromOrderByDateDesc(email);
//     }

//     // -----------------------
//     // DOWNLOAD ATTACHMENT
//     // -----------------------
//     @GetMapping("/attachment/{id}")
//     public ResponseEntity<?> downloadAttachment(@PathVariable String id) {
//         try {
//             Mail mail = mailRepository.findById(id).orElse(null);
//             if (mail == null || mail.getAttachment() == null)
//                 return ResponseEntity.notFound().build();

//             InputStreamResource resource = new InputStreamResource(new ByteArrayInputStream(mail.getAttachment()));

//             return ResponseEntity.ok()
//                     .header("X-Filename", mail.getAttachmentName())
//                     .contentType(MediaType.parseMediaType(mail.getAttachmentType()))
//                     .body(resource);

//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error downloading file");
//         }
//     }
// }


// package com.example.randommail.controller;

// import com.example.randommail.model.Mail;
// import com.example.randommail.repository.MailRepository;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.core.io.InputStreamResource;
// import org.springframework.http.MediaType;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;
// import org.springframework.web.multipart.MultipartFile;

// import java.io.ByteArrayInputStream;
// import java.util.Date;
// import java.util.List;

// @RestController
// @RequestMapping("/api/mail")
// @CrossOrigin(origins = "http://localhost:3000")
// public class MailController {

//     @Autowired
//     private MailRepository mailRepository;

//     // -----------------------------------
//     // SEND MAIL (WITHOUT ATTACHMENT)
//     // -----------------------------------
//     @PostMapping("/send")
//     public String sendMail(@RequestBody Mail mail) {
//         mail.setDate(new Date());
//         mailRepository.save(mail);
//         return "Mail Sent";
//     }

//     // -----------------------------------
//     // SEND MAIL WITH ATTACHMENT
//     // -----------------------------------
//     @PostMapping(value = "/send-with-attachment", consumes = {"multipart/form-data"})
//     public String sendMailWithAttachment(
//             @RequestPart("mail") Mail mail,
//             @RequestPart(value = "file", required = false) MultipartFile file
//     ) {
//         try {
//             mail.setDate(new Date());

//             if (file != null && !file.isEmpty()) {
//                 mail.setAttachmentName(file.getOriginalFilename());
//                 mail.setAttachmentType(file.getContentType());
//                 mail.setAttachment(file.getBytes());
//             }

//             mailRepository.save(mail);
//             return "Mail Sent with Attachment";
//         } catch (Exception e) {
//             e.printStackTrace();
//             return "Error sending mail";
//         }
//     }

//     // -----------------------------------
//     // INBOX (latest first)
//     // -----------------------------------
//     @GetMapping("/inbox/{email}")
//     public List<Mail> getInbox(@PathVariable String email) {
//         return mailRepository.findByToOrderByDateDesc(email);
//     }

//     // -----------------------------------
//     // SENT MAILS (latest first)
//     // -----------------------------------
//     @GetMapping("/sent/{email}")
//     public List<Mail> getSent(@PathVariable String email) {
//         return mailRepository.findByFromOrderByDateDesc(email);
//     }

//     // -----------------------------------
//     // DOWNLOAD ATTACHMENT
//     // -----------------------------------
//     @GetMapping("/attachment/{id}")
//     public ResponseEntity<?> downloadAttachment(@PathVariable String id) {
//         try {
//             Mail mail = mailRepository.findById(id).orElse(null);
//             if (mail == null || mail.getAttachment() == null) {
//                 return ResponseEntity.notFound().build();
//             }

//             InputStreamResource resource =
//                     new InputStreamResource(new ByteArrayInputStream(mail.getAttachment()));

//             return ResponseEntity.ok()
//                     .header("X-Filename", mail.getAttachmentName())
//                     .contentType(MediaType.parseMediaType(mail.getAttachmentType()))
//                     .body(resource);

//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error downloading attachment");
//         }
//     }
// }



// package com.example.randommail.controller;

// import com.example.randommail.model.Mail;
// import com.example.randommail.repository.MailRepository;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.core.io.InputStreamResource;
// import org.springframework.http.MediaType;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;
// import org.springframework.web.multipart.MultipartFile;

// import java.io.ByteArrayInputStream;
// import java.util.Date;
// import java.util.List;

// @RestController
// @RequestMapping("/api/mail")
// @CrossOrigin(origins = "http://localhost:3000")
// public class MailController {

//     @Autowired
//     private MailRepository mailRepository;

//     // -----------------------------------
//     // SEND MAIL (WITHOUT ATTACHMENT)
//     // -----------------------------------
//     @PostMapping("/send")
//     public String sendMail(@RequestBody Mail mail) {
//         mail.setDate(new Date());
//         mailRepository.save(mail);
//         return "Mail Sent";
//     }

//     // -----------------------------------
//     // SEND MAIL WITH ATTACHMENT
//     // -----------------------------------
//     @PostMapping(value = "/send-with-attachment", consumes = {"multipart/form-data"})
//     public String sendMailWithAttachment(
//             @RequestPart("mail") Mail mail,
//             @RequestPart(value = "file", required = false) MultipartFile file
//     ) {
//         try {
//             mail.setDate(new Date());

//             if (file != null && !file.isEmpty()) {
//                 mail.setAttachmentName(file.getOriginalFilename());
//                 mail.setAttachmentType(file.getContentType());
//                 mail.setAttachment(file.getBytes());
//             }

//             mailRepository.save(mail);
//             return "Mail Sent with Attachment";
//         } catch (Exception e) {
//             e.printStackTrace();
//             return "Error sending mail";
//         }
//     }

//     // -----------------------------------
//     // INBOX (latest first)
//     // -----------------------------------
//     @GetMapping("/inbox/{email}")
//     public List<Mail> getInbox(@PathVariable String email) {
//         return mailRepository.findByToOrderByDateDesc(email);
//     }

//     // -----------------------------------
//     // SENT MAILS (latest first)
//     // -----------------------------------
//     @GetMapping("/sent/{email}")
//     public List<Mail> getSent(@PathVariable String email) {
//         return mailRepository.findByFromOrderByDateDesc(email);
//     }

//     // -----------------------------------
//     // DOWNLOAD ATTACHMENT
//     // -----------------------------------
//     @GetMapping("/attachment/{id}")
//     public ResponseEntity<?> downloadAttachment(@PathVariable String id) {
//         try {
//             Mail mail = mailRepository.findById(id).orElse(null);
//             if (mail == null || mail.getAttachment() == null) {
//                 return ResponseEntity.notFound().build();
//             }

//             InputStreamResource resource =
//                     new InputStreamResource(new ByteArrayInputStream(mail.getAttachment()));

//             return ResponseEntity.ok()
//                     .header("X-Filename", mail.getAttachmentName())
//                     .contentType(MediaType.parseMediaType(mail.getAttachmentType()))
//                     .body(resource);

//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error downloading attachment");
//         }
//     }

//     // -----------------------------------
//     // MARK MAIL AS READ
//     // -----------------------------------
//     @PutMapping("/mark-read/{id}")
//     public void markAsRead(@PathVariable String id) {
//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail != null) {
//             mail.setRead(true);
//             mailRepository.save(mail);
//         }
//     }
// }



// package com.example.randommail.controller;

// import com.example.randommail.model.Mail;
// import com.example.randommail.repository.MailRepository;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.core.io.InputStreamResource;
// import org.springframework.http.MediaType;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;
// import org.springframework.web.multipart.MultipartFile;

// import java.io.ByteArrayInputStream;
// import java.util.Date;
// import java.util.List;

// @RestController
// @RequestMapping("/api/mail")
// @CrossOrigin(origins = "http://localhost:3000")
// public class MailController {

//     @Autowired
//     private MailRepository mailRepository;

//     // -----------------------------------
//     // SEND MAIL (WITHOUT ATTACHMENT)
//     // -----------------------------------
//     @PostMapping("/send")
//     public String sendMail(@RequestBody Mail mail) {
//         mail.setDate(new Date());
//         mailRepository.save(mail);
//         return "Mail Sent";
//     }

//     // -----------------------------------
//     // SEND MAIL WITH ATTACHMENT
//     // -----------------------------------
//     @PostMapping(value = "/send-with-attachment", consumes = {"multipart/form-data"})
//     public String sendMailWithAttachment(
//             @RequestPart("mail") Mail mail,
//             @RequestPart(value = "file", required = false) MultipartFile file
//     ) {
//         try {
//             mail.setDate(new Date());

//             if (file != null && !file.isEmpty()) {
//                 mail.setAttachmentName(file.getOriginalFilename());
//                 mail.setAttachmentType(file.getContentType());
//                 mail.setAttachment(file.getBytes());
//             }

//             mailRepository.save(mail);
//             return "Mail Sent with Attachment";
//         } catch (Exception e) {
//             e.printStackTrace();
//             return "Error sending mail";
//         }
//     }

//     // -----------------------------------
//     // INBOX (latest first)
//     // -----------------------------------
//     @GetMapping("/inbox/{email}")
//     public List<Mail> getInbox(@PathVariable String email) {
//         return mailRepository.findByToOrderByDateDesc(email);
//     }

//     // -----------------------------------
//     // SENT MAILS (latest first)
//     // -----------------------------------
//     @GetMapping("/sent/{email}")
//     public List<Mail> getSent(@PathVariable String email) {
//         return mailRepository.findByFromOrderByDateDesc(email);
//     }

//     // -----------------------------------
//     // DOWNLOAD ATTACHMENT
//     // -----------------------------------
//     @GetMapping("/attachment/{id}")
//     public ResponseEntity<?> downloadAttachment(@PathVariable String id) {
//         try {
//             Mail mail = mailRepository.findById(id).orElse(null);
//             if (mail == null || mail.getAttachment() == null) {
//                 return ResponseEntity.notFound().build();
//             }

//             InputStreamResource resource =
//                     new InputStreamResource(new ByteArrayInputStream(mail.getAttachment()));

//             return ResponseEntity.ok()
//                     .header("X-Filename", mail.getAttachmentName())
//                     .contentType(MediaType.parseMediaType(mail.getAttachmentType()))
//                     .body(resource);

//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error downloading attachment");
//         }
//     }

//     // -----------------------------------
//     // MARK MAIL AS READ
//     // -----------------------------------
//     @PutMapping("/mark-read/{id}")
//     public void markAsRead(@PathVariable String id) {
//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail != null) {
//             mail.setRead(true);
//             mailRepository.save(mail);
//         }
//     }

//     // -----------------------------------
//     // DELETE MAIL
//     // -----------------------------------
//     @DeleteMapping("/delete/{id}")
//     public ResponseEntity<?> deleteMail(@PathVariable String id) {
//         try {
//             if (!mailRepository.existsById(id)) {
//                 return ResponseEntity.notFound().build();
//             }
//             mailRepository.deleteById(id);
//             return ResponseEntity.ok("Mail deleted successfully");
//         } catch (Exception e) {
//             e.printStackTrace();
//             return ResponseEntity.status(500).body("Error deleting mail");
//         }
//     }
// }


// package com.example.randommail.controller;

// import com.example.randommail.model.Mail;
// import com.example.randommail.repository.MailRepository;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.core.io.InputStreamResource;
// import org.springframework.http.MediaType;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;
// import org.springframework.web.multipart.MultipartFile;

// import java.io.ByteArrayInputStream;
// import java.util.Date;
// import java.util.List;

// @RestController
// @RequestMapping("/api/mail")
// @CrossOrigin(origins = "http://localhost:3000")
// public class MailController {

//     @Autowired
//     private MailRepository mailRepository;

//     // -----------------------------------
//     // SEND MAIL (WITHOUT ATTACHMENT)
//     // -----------------------------------
//     @PostMapping("/send")
//     public String sendMail(@RequestBody Mail mail) {
//         mail.setDate(new Date());
//         mailRepository.save(mail);
//         return "Mail Sent";
//     }

//     // -----------------------------------
//     // SEND MAIL WITH ATTACHMENT
//     // -----------------------------------
//     @PostMapping(value = "/send-with-attachment", consumes = {"multipart/form-data"})
//     public String sendMailWithAttachment(
//             @RequestPart("mail") Mail mail,
//             @RequestPart(value = "file", required = false) MultipartFile file
//     ) {
//         try {
//             mail.setDate(new Date());

//             if (file != null && !file.isEmpty()) {
//                 mail.setAttachmentName(file.getOriginalFilename());
//                 mail.setAttachmentType(file.getContentType());
//                 mail.setAttachment(file.getBytes());
//             }

//             mailRepository.save(mail);
//             return "Mail Sent with Attachment";
//         } catch (Exception e) {
//             e.printStackTrace();
//             return "Error sending mail";
//         }
//     }

//     // -----------------------------------
//     // INBOX (exclude deleted)
//     // -----------------------------------
//     @GetMapping("/inbox/{email}")
//     public List<Mail> getInbox(@PathVariable String email) {
//         return mailRepository.findByToAndDeletedByReceiverFalseOrderByDateDesc(email);
//     }

//     // -----------------------------------
//     // SENT MAILS (latest first)
//     // -----------------------------------
//     @GetMapping("/sent/{email}")
//     public List<Mail> getSent(@PathVariable String email) {
//         return mailRepository.findByFromOrderByDateDesc(email);
//     }

//     // -----------------------------------
//     // DOWNLOAD ATTACHMENT
//     // -----------------------------------
//     @GetMapping("/attachment/{id}")
//     public ResponseEntity<?> downloadAttachment(@PathVariable String id) {
//         try {
//             Mail mail = mailRepository.findById(id).orElse(null);
//             if (mail == null || mail.getAttachment() == null) {
//                 return ResponseEntity.notFound().build();
//             }

//             InputStreamResource resource =
//                     new InputStreamResource(new ByteArrayInputStream(mail.getAttachment()));

//             return ResponseEntity.ok()
//                     .header("X-Filename", mail.getAttachmentName())
//                     .contentType(MediaType.parseMediaType(mail.getAttachmentType()))
//                     .body(resource);

//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error downloading attachment");
//         }
//     }

//     // -----------------------------------
//     // MARK MAIL AS READ
//     // -----------------------------------
//     @PutMapping("/mark-read/{id}")
//     public void markAsRead(@PathVariable String id) {
//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail != null) {
//             mail.setRead(true);
//             mailRepository.save(mail);
//         }
//     }

//     // -----------------------------------
//     // DELETE MAIL
//     // -----------------------------------
//     @DeleteMapping("/delete/{id}/{folder}/{userEmail}")
//     public ResponseEntity<String> deleteMail(
//             @PathVariable String id,
//             @PathVariable String folder,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if ("inbox".equals(folder)) {
//                 if (mail.getTo().equals(userEmail)) {
//                     mail.setDeletedByReceiver(true);
//                     mailRepository.save(mail);
//                 }
//             } else if ("sent".equals(folder)) {
//                 // delete completely
//                 mailRepository.deleteById(id);
//             }

//             return ResponseEntity.ok("Mail deleted successfully");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error deleting mail");
//         }
//     }
// }


// package com.example.randommail.controller;

// import com.example.randommail.model.Mail;
// import com.example.randommail.repository.MailRepository;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.core.io.InputStreamResource;
// import org.springframework.http.MediaType;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;
// import org.springframework.web.multipart.MultipartFile;

// import java.io.ByteArrayInputStream;
// import java.util.Date;
// import java.util.List;

// @RestController
// @RequestMapping("/api/mail")
// @CrossOrigin(origins = "http://localhost:3000")
// public class MailController {

//     @Autowired
//     private MailRepository mailRepository;

//     // -----------------------------------
//     // SEND MAIL (WITHOUT ATTACHMENT)
//     // -----------------------------------
//     @PostMapping("/send")
//     public String sendMail(@RequestBody Mail mail) {
//         mail.setDate(new Date());
//         mailRepository.save(mail);
//         return "Mail Sent";
//     }

//     // -----------------------------------
//     // SEND MAIL WITH ATTACHMENT
//     // -----------------------------------
//     @PostMapping(value = "/send-with-attachment", consumes = {"multipart/form-data"})
//     public String sendMailWithAttachment(
//             @RequestPart("mail") Mail mail,
//             @RequestPart(value = "file", required = false) MultipartFile file
//     ) {
//         try {
//             mail.setDate(new Date());

//             if (file != null && !file.isEmpty()) {
//                 mail.setAttachmentName(file.getOriginalFilename());
//                 mail.setAttachmentType(file.getContentType());
//                 mail.setAttachment(file.getBytes());
//             }

//             mailRepository.save(mail);
//             return "Mail Sent with Attachment";
//         } catch (Exception e) {
//             e.printStackTrace();
//             return "Error sending mail";
//         }
//     }

//     // -----------------------------------
//     // INBOX (exclude deleted)
//     // -----------------------------------
//     @GetMapping("/inbox/{email}")
//     public List<Mail> getInbox(@PathVariable String email) {
//         return mailRepository.findByToAndDeletedByReceiverFalseOrderByDateDesc(email);
//     }

//     // -----------------------------------
//     // SENT MAILS (latest first)
//     // -----------------------------------
//     @GetMapping("/sent/{email}")
//     public List<Mail> getSent(@PathVariable String email) {
//         return mailRepository.findByFromOrderByDateDesc(email);
//     }

//     // -----------------------------------
//     // DOWNLOAD ATTACHMENT
//     // -----------------------------------
//     @GetMapping("/attachment/{id}")
//     public ResponseEntity<?> downloadAttachment(@PathVariable String id) {
//         try {
//             Mail mail = mailRepository.findById(id).orElse(null);
//             if (mail == null || mail.getAttachment() == null) {
//                 return ResponseEntity.notFound().build();
//             }

//             InputStreamResource resource =
//                     new InputStreamResource(new ByteArrayInputStream(mail.getAttachment()));

//             return ResponseEntity.ok()
//                     .header("X-Filename", mail.getAttachmentName())
//                     .contentType(MediaType.parseMediaType(mail.getAttachmentType()))
//                     .body(resource);

//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error downloading attachment");
//         }
//     }

//     // -----------------------------------
//     // MARK MAIL AS READ
//     // -----------------------------------
//     @PutMapping("/mark-read/{id}")
//     public void markAsRead(@PathVariable String id) {
//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail != null) {
//             mail.setRead(true);
//             mailRepository.save(mail);
//         }
//     }

//     // -----------------------------------
//     // DELETE MAIL (soft delete for inbox)
//     // -----------------------------------
//     @DeleteMapping("/delete/{id}/{folder}/{userEmail}")
//     public ResponseEntity<String> deleteMail(
//             @PathVariable String id,
//             @PathVariable String folder,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if ("inbox".equals(folder)) {
//                 if (mail.getTo().equals(userEmail)) {
//                     mail.setDeletedByReceiver(true);
//                     mailRepository.save(mail);
//                 }
//             } else if ("sent".equals(folder)) {
//                 mailRepository.deleteById(id);   // permanent delete
//             }

//             return ResponseEntity.ok("Mail deleted successfully");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error deleting mail");
//         }
//     }

//     // -----------------------------------
//     // TRASH (deleted mails within 30 days)
//     // -----------------------------------
//     @GetMapping("/trash/{email}")
//     public List<Mail> getTrash(@PathVariable String email) {
//         Date thirtyDaysAgo = new Date(System.currentTimeMillis() - (30L * 24 * 60 * 60 * 1000));
//         return mailRepository.findByToAndDeletedByReceiverTrueAndDateAfterOrderByDateDesc(
//                 email,
//                 thirtyDaysAgo
//         );
//     }

//     // -----------------------------------
//     // RESTORE MAIL (undo delete)
//     // -----------------------------------
//     @PutMapping("/restore/{id}/{email}")
//     public ResponseEntity<String> restoreMail(
//             @PathVariable String id,
//             @PathVariable String email) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         if (mail.getTo().equals(email)) {
//             mail.setDeletedByReceiver(false);
//             mailRepository.save(mail);
//             return ResponseEntity.ok("Mail restored successfully");
//         }

//         return ResponseEntity.badRequest().body("Not allowed");
//     }

//     // -----------------------------------
//     // CHECK IF USER EXISTS
//     // -----------------------------------
//     @GetMapping("/user-exists/{email}")
//     public boolean userExists(@PathVariable String email) {
//         return mailRepository.existsByFrom(email) || mailRepository.existsByTo(email);
//     }

//     // -----------------------------------
//     // CLEANUP OLD TRASH (Optional)
//     // -----------------------------------
//     @DeleteMapping("/cleanup")
//     public String cleanupOldDeletedMails() {
//         Date thirtyDaysAgo = new Date(System.currentTimeMillis() - (30L * 24 * 60 * 60 * 1000));

//         List<Mail> mails = mailRepository.findByDeletedByReceiverTrueAndDateBefore(thirtyDaysAgo);

//         for (Mail m : mails) {
//             mailRepository.delete(m);
//         }

//         return "Cleanup completed";
//     }

// }



// package com.example.randommail.controller;

// import com.example.randommail.model.Mail;
// import com.example.randommail.repository.MailRepository;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.core.io.InputStreamResource;
// import org.springframework.http.MediaType;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;
// import org.springframework.web.multipart.MultipartFile;

// import java.io.ByteArrayInputStream;
// import java.util.Date;
// import java.util.List;

// @RestController
// @RequestMapping("/api/mail")
// @CrossOrigin(origins = "http://localhost:3000")
// public class MailController {

//     @Autowired
//     private MailRepository mailRepository;

//     // -----------------------------------
//     // SEND MAIL (WITHOUT ATTACHMENT)
//     // -----------------------------------
//     @PostMapping("/send")
//     public String sendMail(@RequestBody Mail mail) {
//         mail.setDate(new Date());
//         mailRepository.save(mail);
//         return "Mail Sent";
//     }

//     // -----------------------------------
//     // SEND MAIL WITH ATTACHMENT
//     // -----------------------------------
//     @PostMapping(value = "/send-with-attachment", consumes = {"multipart/form-data"})
//     public String sendMailWithAttachment(
//             @RequestPart("mail") Mail mail,
//             @RequestPart(value = "file", required = false) MultipartFile file
//     ) {
//         try {
//             mail.setDate(new Date());

//             if (file != null && !file.isEmpty()) {
//                 mail.setAttachmentName(file.getOriginalFilename());
//                 mail.setAttachmentType(file.getContentType());
//                 mail.setAttachment(file.getBytes());
//             }

//             mailRepository.save(mail);
//             return "Mail Sent with Attachment";
//         } catch (Exception e) {
//             e.printStackTrace();
//             return "Error sending mail";
//         }
//     }

//     // -----------------------------------
//     // INBOX (exclude deleted)
//     // -----------------------------------
//     @GetMapping("/inbox/{email}")
//     public List<Mail> getInbox(@PathVariable String email) {
//         return mailRepository.findByToAndDeletedByReceiverFalseOrderByDateDesc(email);
//     }

//     // -----------------------------------
//     // SENT MAILS (latest first)
//     // -----------------------------------
//     @GetMapping("/sent/{email}")
//     public List<Mail> getSent(@PathVariable String email) {
//         return mailRepository.findByFromOrderByDateDesc(email);
//     }

//     // -----------------------------------
//     // TRASH MAILS
//     // -----------------------------------
//     @GetMapping("/trash/{email}")
//     public List<Mail> getTrash(@PathVariable String email) {
//         return mailRepository.findByToAndDeletedByReceiverTrueOrderByDateDesc(email);
//     }

//     // -----------------------------------
//     // RESTORE MAIL FROM TRASH
//     // -----------------------------------
//     @PutMapping("/restore/{id}/{userEmail}")
//     public ResponseEntity<String> restoreMail(
//             @PathVariable String id,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if (mail.getTo().equals(userEmail)) {
//                 mail.setDeletedByReceiver(false);
//                 mailRepository.save(mail);
//             }
//             return ResponseEntity.ok("Mail restored successfully");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error restoring mail");
//         }
//     }

//     // -----------------------------------
//     // PERMANENT DELETE FROM TRASH
//     // -----------------------------------
//     @DeleteMapping("/trash-delete/{id}/{userEmail}")
//     public ResponseEntity<String> permanentDelete(
//             @PathVariable String id,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if (mail.getTo().equals(userEmail)) {
//                 mailRepository.deleteById(id);
//             }
//             return ResponseEntity.ok("Mail permanently deleted");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error deleting mail");
//         }
//     }

//     // -----------------------------------
//     // DOWNLOAD ATTACHMENT
//     // -----------------------------------
//     @GetMapping("/attachment/{id}")
//     public ResponseEntity<?> downloadAttachment(@PathVariable String id) {
//         try {
//             Mail mail = mailRepository.findById(id).orElse(null);
//             if (mail == null || mail.getAttachment() == null) {
//                 return ResponseEntity.notFound().build();
//             }

//             InputStreamResource resource =
//                     new InputStreamResource(new ByteArrayInputStream(mail.getAttachment()));

//             return ResponseEntity.ok()
//                     .header("X-Filename", mail.getAttachmentName())
//                     .contentType(MediaType.parseMediaType(mail.getAttachmentType()))
//                     .body(resource);

//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error downloading attachment");
//         }
//     }

//     // -----------------------------------
//     // MARK MAIL AS READ
//     // -----------------------------------
//     @PutMapping("/mark-read/{id}")
//     public void markAsRead(@PathVariable String id) {
//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail != null) {
//             mail.setRead(true);
//             mailRepository.save(mail);
//         }
//     }

//     // -----------------------------------
//     // DELETE MAIL
//     // -----------------------------------
//     @DeleteMapping("/delete/{id}/{folder}/{userEmail}")
//     public ResponseEntity<String> deleteMail(
//             @PathVariable String id,
//             @PathVariable String folder,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if ("inbox".equals(folder)) {
//                 if (mail.getTo().equals(userEmail)) {
//                     mail.setDeletedByReceiver(true);
//                     mailRepository.save(mail);
//                 }
//             } else if ("sent".equals(folder)) {
//                 // delete completely
//                 mailRepository.deleteById(id);
//             }

//             return ResponseEntity.ok("Mail deleted successfully");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error deleting mail");
//         }
//     }
// }



// package com.example.randommail.controller;

// import com.example.randommail.model.Mail;
// import com.example.randommail.repository.MailRepository;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.core.io.InputStreamResource;
// import org.springframework.http.MediaType;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;
// import org.springframework.web.multipart.MultipartFile;

// import java.io.ByteArrayInputStream;
// import java.util.Date;
// import java.util.List;

// @RestController
// @RequestMapping("/api/mail")
// @CrossOrigin(origins = "http://localhost:3000")
// public class MailController {

//     @Autowired
//     private MailRepository mailRepository;

//     // -----------------------------------
//     // SEND MAIL (WITHOUT ATTACHMENT)
//     // -----------------------------------
//     @PostMapping("/send")
//     public String sendMail(@RequestBody Mail mail) {
//         mail.setDate(new Date());
//         mailRepository.save(mail);
//         return "Mail Sent";
//     }

//     // -----------------------------------
//     // SEND MAIL WITH ATTACHMENT
//     // -----------------------------------
//     @PostMapping(value = "/send-with-attachment", consumes = {"multipart/form-data"})
//     public String sendMailWithAttachment(
//             @RequestPart("mail") Mail mail,
//             @RequestPart(value = "file", required = false) MultipartFile file
//     ) {
//         try {
//             mail.setDate(new Date());

//             if (file != null && !file.isEmpty()) {
//                 mail.setAttachmentName(file.getOriginalFilename());
//                 mail.setAttachmentType(file.getContentType());
//                 mail.setAttachment(file.getBytes());
//             }

//             mailRepository.save(mail);
//             return "Mail Sent with Attachment";
//         } catch (Exception e) {
//             e.printStackTrace();
//             return "Error sending mail";
//         }
//     }

//     // -----------------------------------
//     // INBOX (exclude deleted)
//     // -----------------------------------
//     @GetMapping("/inbox/{email}")
//     public List<Mail> getInbox(@PathVariable String email) {
//         return mailRepository.findByToAndDeletedByReceiverFalseOrderByDateDesc(email);
//     }

//     // -----------------------------------
//     // SENT MAILS (latest first)
//     // -----------------------------------
//     @GetMapping("/sent/{email}")
//     public List<Mail> getSent(@PathVariable String email) {
//         return mailRepository.findByFromOrderByDateDesc(email);
//     }

//     // -----------------------------------
//     // TRASH MAILS
//     // -----------------------------------
//     @GetMapping("/trash/{email}")
//     public List<Mail> getTrash(@PathVariable String email) {
//         List<Mail> inboxTrash = mailRepository.findByToAndDeletedByReceiverTrueOrderByDateDesc(email);
//         List<Mail> sentTrash = mailRepository.findByFromAndDeletedBySenderTrueOrderByDateDesc(email);
//         inboxTrash.addAll(sentTrash);
//         inboxTrash.sort((a, b) -> b.getDate().compareTo(a.getDate()));
//         return inboxTrash;
//     }

//     // -----------------------------------
//     // RESTORE MAIL FROM TRASH
//     // -----------------------------------
//     @PutMapping("/restore/{id}/{userEmail}")
//     public ResponseEntity<String> restoreMail(
//             @PathVariable String id,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if (mail.getTo().equals(userEmail)) {
//                 mail.setDeletedByReceiver(false);
//             }
//             if (mail.getFrom().equals(userEmail)) {
//                 mail.setDeletedBySender(false);
//             }
//             mailRepository.save(mail);
//             return ResponseEntity.ok("Mail restored successfully");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error restoring mail");
//         }
//     }

//     // -----------------------------------
//     // PERMANENT DELETE FROM TRASH
//     // -----------------------------------
//     @DeleteMapping("/trash-delete/{id}/{userEmail}")
//     public ResponseEntity<String> permanentDelete(
//             @PathVariable String id,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if (mail.getTo().equals(userEmail) || mail.getFrom().equals(userEmail)) {
//                 mailRepository.deleteById(id);
//             }
//             return ResponseEntity.ok("Mail permanently deleted");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error deleting mail");
//         }
//     }

//     // -----------------------------------
//     // DOWNLOAD ATTACHMENT
//     // -----------------------------------
//     @GetMapping("/attachment/{id}")
//     public ResponseEntity<?> downloadAttachment(@PathVariable String id) {
//         try {
//             Mail mail = mailRepository.findById(id).orElse(null);
//             if (mail == null || mail.getAttachment() == null) {
//                 return ResponseEntity.notFound().build();
//             }

//             InputStreamResource resource =
//                     new InputStreamResource(new ByteArrayInputStream(mail.getAttachment()));

//             return ResponseEntity.ok()
//                     .header("X-Filename", mail.getAttachmentName())
//                     .contentType(MediaType.parseMediaType(mail.getAttachmentType()))
//                     .body(resource);

//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error downloading attachment");
//         }
//     }

//     // -----------------------------------
//     // MARK MAIL AS READ
//     // -----------------------------------
//     @PutMapping("/mark-read/{id}")
//     public void markAsRead(@PathVariable String id) {
//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail != null) {
//             mail.setRead(true);
//             mailRepository.save(mail);
//         }
//     }

//     // -----------------------------------
//     // DELETE MAIL
//     // -----------------------------------
//     @DeleteMapping("/delete/{id}/{folder}/{userEmail}")
//     public ResponseEntity<String> deleteMail(
//             @PathVariable String id,
//             @PathVariable String folder,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if ("inbox".equals(folder)) {
//                 if (mail.getTo().equals(userEmail)) {
//                     mail.setDeletedByReceiver(true);
//                     mailRepository.save(mail);
//                 }
//             } else if ("sent".equals(folder)) {
//                 if (mail.getFrom().equals(userEmail)) {
//                     mail.setDeletedBySender(true);
//                     mailRepository.save(mail);
//                 }
//             }

//             return ResponseEntity.ok("Mail deleted successfully");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error deleting mail");
//         }
//     }
// }



// package com.example.randommail.controller;

// import com.example.randommail.model.Mail;
// import com.example.randommail.repository.MailRepository;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.core.io.InputStreamResource;
// import org.springframework.http.MediaType;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;
// import org.springframework.web.multipart.MultipartFile;

// import java.io.ByteArrayInputStream;
// import java.util.Date;
// import java.util.List;

// @RestController
// @RequestMapping("/api/mail")
// @CrossOrigin(origins = "http://localhost:3000")
// public class MailController {

//     @Autowired
//     private MailRepository mailRepository;

//     // ------------------ SEND MAIL ------------------
//     @PostMapping("/send")
//     public String sendMail(@RequestBody Mail mail) {
//         mail.setDate(new Date());
//         mailRepository.save(mail);
//         return "Mail Sent";
//     }

//     // ------------------ SEND MAIL WITH ATTACHMENT ------------------
//     @PostMapping(value = "/send-with-attachment", consumes = {"multipart/form-data"})
//     public String sendMailWithAttachment(
//             @RequestPart("mail") Mail mail,
//             @RequestPart(value = "file", required = false) MultipartFile file
//     ) {
//         try {
//             mail.setDate(new Date());

//             if (file != null && !file.isEmpty()) {
//                 mail.setAttachmentName(file.getOriginalFilename());
//                 mail.setAttachmentType(file.getContentType());
//                 mail.setAttachment(file.getBytes());
//             }

//             mailRepository.save(mail);
//             return "Mail Sent with Attachment";
//         } catch (Exception e) {
//             e.printStackTrace();
//             return "Error sending mail";
//         }
//     }

//     // ------------------ INBOX ------------------
//     @GetMapping("/inbox/{email}")
//     public List<Mail> getInbox(@PathVariable String email) {
//         return mailRepository.findByToAndDeletedByReceiverFalseOrderByDateDesc(email);
//     }

//     // ------------------ SENT ------------------
//     @GetMapping("/sent/{email}")
//     public List<Mail> getSent(@PathVariable String email) {
//         return mailRepository.findByFromOrderByDateDesc(email);
//     }

//     // ------------------ TRASH ------------------
//     @GetMapping("/trash/{email}")
//     public List<Mail> getTrash(@PathVariable String email) {
//         List<Mail> inboxTrash = mailRepository.findByToAndDeletedByReceiverTrueOrderByDateDesc(email);
//         List<Mail> sentTrash = mailRepository.findByFromAndDeletedBySenderTrueOrderByDateDesc(email);
//         inboxTrash.addAll(sentTrash);
//         inboxTrash.sort((a, b) -> b.getDate().compareTo(a.getDate()));
//         return inboxTrash;
//     }

//     // ------------------ RESTORE MAIL FROM TRASH ------------------
//     @PutMapping("/restore/{id}/{userEmail}")
//     public ResponseEntity<String> restoreMail(
//             @PathVariable String id,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if (mail.getTo().equals(userEmail)) {
//                 mail.setDeletedByReceiver(false);
//             } else if (mail.getFrom().equals(userEmail)) {
//                 mail.setDeletedBySender(false);
//             }
//             mailRepository.save(mail);
//             return ResponseEntity.ok("Mail restored successfully");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error restoring mail");
//         }
//     }

//     // ------------------ PERMANENT DELETE ------------------
//     @DeleteMapping("/trash-delete/{id}/{userEmail}")
//     public ResponseEntity<String> permanentDelete(
//             @PathVariable String id,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if (mail.getTo().equals(userEmail) || mail.getFrom().equals(userEmail)) {
//                 mailRepository.deleteById(id);
//             }
//             return ResponseEntity.ok("Mail permanently deleted");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error deleting mail");
//         }
//     }

//     // ------------------ DOWNLOAD ATTACHMENT ------------------
//     @GetMapping("/attachment/{id}")
//     public ResponseEntity<?> downloadAttachment(@PathVariable String id) {
//         try {
//             Mail mail = mailRepository.findById(id).orElse(null);
//             if (mail == null || mail.getAttachment() == null) {
//                 return ResponseEntity.notFound().build();
//             }

//             InputStreamResource resource =
//                     new InputStreamResource(new ByteArrayInputStream(mail.getAttachment()));

//             return ResponseEntity.ok()
//                     .header("X-Filename", mail.getAttachmentName())
//                     .contentType(MediaType.parseMediaType(mail.getAttachmentType()))
//                     .body(resource);

//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error downloading attachment");
//         }
//     }

//     // ------------------ MARK MAIL AS READ ------------------
//     @PutMapping("/mark-read/{id}")
//     public void markAsRead(@PathVariable String id) {
//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail != null) {
//             mail.setRead(true);
//             mailRepository.save(mail);
//         }
//     }

//     // ------------------ DELETE MAIL ------------------
//     @DeleteMapping("/delete/{id}/{folder}/{userEmail}")
//     public ResponseEntity<String> deleteMail(
//             @PathVariable String id,
//             @PathVariable String folder,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if ("inbox".equals(folder)) {
//                 if (mail.getTo().equals(userEmail)) {
//                     mail.setDeletedByReceiver(true);
//                     mailRepository.save(mail);
//                 }
//             } else if ("sent".equals(folder)) {
//                 if (mail.getFrom().equals(userEmail)) {
//                     mail.setDeletedBySender(true);
//                     mailRepository.save(mail);
//                 }
//             }

//             return ResponseEntity.ok("Mail deleted successfully");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error deleting mail");
//         }
//     }
// }


// package com.example.randommail.controller;

// import com.example.randommail.model.Mail;
// import com.example.randommail.repository.MailRepository;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.core.io.InputStreamResource;
// import org.springframework.http.MediaType;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;
// import org.springframework.web.multipart.MultipartFile;

// import java.io.ByteArrayInputStream;
// import java.util.Date;
// import java.util.List;

// @RestController
// @RequestMapping("/api/mail")
// @CrossOrigin(origins = "http://localhost:3000")
// public class MailController {

//     @Autowired
//     private MailRepository mailRepository;

//     // -----------------------------------
//     // SEND MAIL (WITHOUT ATTACHMENT)
//     // -----------------------------------
//     @PostMapping("/send")
//     public String sendMail(@RequestBody Mail mail) {
//         mail.setDate(new Date());
//         mailRepository.save(mail);
//         return "Mail Sent";
//     }

//     // -----------------------------------
//     // SEND MAIL WITH ATTACHMENT
//     // -----------------------------------
//     @PostMapping(value = "/send-with-attachment", consumes = {"multipart/form-data"})
//     public String sendMailWithAttachment(
//             @RequestPart("mail") Mail mail,
//             @RequestPart(value = "file", required = false) MultipartFile file
//     ) {
//         try {
//             mail.setDate(new Date());

//             if (file != null && !file.isEmpty()) {
//                 mail.setAttachmentName(file.getOriginalFilename());
//                 mail.setAttachmentType(file.getContentType());
//                 mail.setAttachment(file.getBytes());
//             }

//             mailRepository.save(mail);
//             return "Mail Sent with Attachment";
//         } catch (Exception e) {
//             e.printStackTrace();
//             return "Error sending mail";
//         }
//     }

//     // -----------------------------------
//     // INBOX (exclude deleted)
//     // -----------------------------------
//     @GetMapping("/inbox/{email}")
//     public List<Mail> getInbox(@PathVariable String email) {
//         return mailRepository.findByToAndDeletedByReceiverFalseOrderByDateDesc(email);
//     }

//     // -----------------------------------
//     // SENT MAILS (latest first)
//     // -----------------------------------
//     @GetMapping("/sent/{email}")
//     public List<Mail> getSent(@PathVariable String email) {
//         return mailRepository.findByFromOrderByDateDesc(email);
//     }

//     // -----------------------------------
//     // TRASH MAILS
//     // -----------------------------------
//     @GetMapping("/trash/{email}")
//     public List<Mail> getTrash(@PathVariable String email) {
//         // Mails deleted by receiver (inbox)
//         List<Mail> inboxTrash = mailRepository.findByToAndDeletedByReceiverTrueOrderByDateDesc(email);
//         // Mails deleted by sender (sent)
//         List<Mail> sentTrash = mailRepository.findByFromAndDeletedBySenderTrueOrderByDateDesc(email);
//         // Combine both
//         inboxTrash.addAll(sentTrash);
//         // Sort combined list by date descending
//         inboxTrash.sort((a, b) -> b.getDate().compareTo(a.getDate()));
//         return inboxTrash;
//     }

//     // -----------------------------------
//     // RESTORE MAIL FROM TRASH
//     // -----------------------------------
//     @PutMapping("/restore/{id}/{userEmail}")
//     public ResponseEntity<String> restoreMail(
//             @PathVariable String id,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if (mail.getTo().equals(userEmail) && mail.isDeletedByReceiver()) {
//                 mail.setDeletedByReceiver(false);
//                 mailRepository.save(mail);
//             } else if (mail.getFrom().equals(userEmail) && mail.isDeletedBySender()) {
//                 mail.setDeletedBySender(false);
//                 mailRepository.save(mail);
//             }
//             return ResponseEntity.ok("Mail restored successfully");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error restoring mail");
//         }
//     }

//     // -----------------------------------
//     // PERMANENT DELETE FROM TRASH
//     // -----------------------------------
//     @DeleteMapping("/trash-delete/{id}/{userEmail}")
//     public ResponseEntity<String> permanentDelete(
//             @PathVariable String id,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             // Only allow deletion if it's in the user's trash
//             if ((mail.getTo().equals(userEmail) && mail.isDeletedByReceiver()) ||
//                 (mail.getFrom().equals(userEmail) && mail.isDeletedBySender())) {
//                 mailRepository.deleteById(id);
//             }
//             return ResponseEntity.ok("Mail permanently deleted");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error deleting mail");
//         }
//     }

//     // -----------------------------------
//     // DOWNLOAD ATTACHMENT
//     // -----------------------------------
//     @GetMapping("/attachment/{id}")
//     public ResponseEntity<?> downloadAttachment(@PathVariable String id) {
//         try {
//             Mail mail = mailRepository.findById(id).orElse(null);
//             if (mail == null || mail.getAttachment() == null) {
//                 return ResponseEntity.notFound().build();
//             }

//             InputStreamResource resource =
//                     new InputStreamResource(new ByteArrayInputStream(mail.getAttachment()));

//             return ResponseEntity.ok()
//                     .header("X-Filename", mail.getAttachmentName())
//                     .contentType(MediaType.parseMediaType(mail.getAttachmentType()))
//                     .body(resource);

//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error downloading attachment");
//         }
//     }

//     // -----------------------------------
//     // MARK MAIL AS READ
//     // -----------------------------------
//     @PutMapping("/mark-read/{id}")
//     public void markAsRead(@PathVariable String id) {
//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail != null) {
//             mail.setRead(true);
//             mailRepository.save(mail);
//         }
//     }

//     // -----------------------------------
//     // DELETE MAIL
//     // -----------------------------------
//     @DeleteMapping("/delete/{id}/{folder}/{userEmail}")
//     public ResponseEntity<String> deleteMail(
//             @PathVariable String id,
//             @PathVariable String folder,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if ("inbox".equals(folder) && mail.getTo().equals(userEmail)) {
//                 mail.setDeletedByReceiver(true);
//                 mailRepository.save(mail);
//             } else if ("sent".equals(folder) && mail.getFrom().equals(userEmail)) {
//                 mail.setDeletedBySender(true);
//                 mailRepository.save(mail);
//             }

//             return ResponseEntity.ok("Mail deleted successfully");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error deleting mail");
//         }
//     }
// }



// package com.example.randommail.controller;

// import com.example.randommail.model.Mail;
// import com.example.randommail.repository.MailRepository;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.core.io.InputStreamResource;
// import org.springframework.http.MediaType;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;
// import org.springframework.web.multipart.MultipartFile;

// import java.io.ByteArrayInputStream;
// import java.util.Date;
// import java.util.List;

// @RestController
// @RequestMapping("/api/mail")
// @CrossOrigin(origins = "http://localhost:3000")
// public class MailController {

//     @Autowired
//     private MailRepository mailRepository;

//     // -----------------------------------
//     // SEND MAIL (WITHOUT ATTACHMENT)
//     // -----------------------------------
//     @PostMapping("/send")
//     public String sendMail(@RequestBody Mail mail) {
//         mail.setDate(new Date());
//         mailRepository.save(mail);
//         return "Mail Sent";
//     }

//     // -----------------------------------
//     // SEND MAIL WITH ATTACHMENT
//     // -----------------------------------
//     @PostMapping(value = "/send-with-attachment", consumes = {"multipart/form-data"})
//     public String sendMailWithAttachment(
//             @RequestPart("mail") Mail mail,
//             @RequestPart(value = "file", required = false) MultipartFile file
//     ) {
//         try {
//             mail.setDate(new Date());

//             if (file != null && !file.isEmpty()) {
//                 mail.setAttachmentName(file.getOriginalFilename());
//                 mail.setAttachmentType(file.getContentType());
//                 mail.setAttachment(file.getBytes());
//             }

//             mailRepository.save(mail);
//             return "Mail Sent with Attachment";
//         } catch (Exception e) {
//             e.printStackTrace();
//             return "Error sending mail";
//         }
//     }

//     // -----------------------------------
//     // INBOX (exclude deleted)
//     // -----------------------------------
//     @GetMapping("/inbox/{email}")
//     public List<Mail> getInbox(@PathVariable String email) {
//         return mailRepository.findByToAndDeletedByReceiverFalseOrderByDateDesc(email);
//     }

//     // -----------------------------------
//     // SENT MAILS (latest first)
//     // -----------------------------------
//     @GetMapping("/sent/{email}")
//     public List<Mail> getSent(@PathVariable String email) {
//         return mailRepository.findByFromOrderByDateDesc(email);
//     }

//     // -----------------------------------
//     // TRASH MAILS
//     // -----------------------------------
//     @GetMapping("/trash/{email}")
//     public List<Mail> getTrash(@PathVariable String email) {
//         // Mails deleted by receiver (Inbox)
//         List<Mail> inboxTrash = mailRepository.findByToAndDeletedByReceiverTrueOrderByDateDesc(email);
//         // Mails deleted by sender (Sent)
//         List<Mail> sentTrash = mailRepository.findByFromAndDeletedBySenderTrueOrderByDateDesc(email);
//         // Combine both
//         inboxTrash.addAll(sentTrash);
//         // Sort combined list by date descending
//         inboxTrash.sort((a, b) -> b.getDate().compareTo(a.getDate()));
//         return inboxTrash;
//     }

//     // -----------------------------------
//     // RESTORE MAIL FROM TRASH
//     // -----------------------------------
//     @PutMapping("/restore/{id}/{userEmail}")
//     public ResponseEntity<String> restoreMail(
//             @PathVariable String id,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if (mail.getTo().equals(userEmail) && mail.isDeletedByReceiver()) {
//                 mail.setDeletedByReceiver(false);
//                 mailRepository.save(mail);
//             } else if (mail.getFrom().equals(userEmail) && mail.isDeletedBySender()) {
//                 mail.setDeletedBySender(false);
//                 mailRepository.save(mail);
//             }
//             return ResponseEntity.ok("Mail restored successfully");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error restoring mail");
//         }
//     }

//     // -----------------------------------
//     // PERMANENT DELETE FROM TRASH
//     // -----------------------------------
//     @DeleteMapping("/trash-delete/{id}/{userEmail}")
//     public ResponseEntity<String> permanentDelete(
//             @PathVariable String id,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             // Only allow deletion if it's in the user's trash
//             if ((mail.getTo().equals(userEmail) && mail.isDeletedByReceiver()) ||
//                     (mail.getFrom().equals(userEmail) && mail.isDeletedBySender())) {
//                 mailRepository.deleteById(id);
//             }
//             return ResponseEntity.ok("Mail permanently deleted");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error deleting mail");
//         }
//     }

//     // -----------------------------------
//     // DOWNLOAD ATTACHMENT
//     // -----------------------------------
//     @GetMapping("/attachment/{id}")
//     public ResponseEntity<?> downloadAttachment(@PathVariable String id) {
//         try {
//             Mail mail = mailRepository.findById(id).orElse(null);
//             if (mail == null || mail.getAttachment() == null) {
//                 return ResponseEntity.notFound().build();
//             }

//             InputStreamResource resource =
//                     new InputStreamResource(new ByteArrayInputStream(mail.getAttachment()));

//             return ResponseEntity.ok()
//                     .header("X-Filename", mail.getAttachmentName())
//                     .contentType(MediaType.parseMediaType(mail.getAttachmentType()))
//                     .body(resource);

//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error downloading attachment");
//         }
//     }

//     // -----------------------------------
//     // MARK MAIL AS READ
//     // -----------------------------------
//     @PutMapping("/mark-read/{id}")
//     public void markAsRead(@PathVariable String id) {
//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail != null) {
//             mail.setRead(true);
//             mailRepository.save(mail);
//         }
//     }

//     // -----------------------------------
//     // DELETE MAIL
//     // -----------------------------------
//     @DeleteMapping("/delete/{id}/{folder}/{userEmail}")
//     public ResponseEntity<String> deleteMail(
//             @PathVariable String id,
//             @PathVariable String folder,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if ("inbox".equals(folder) && mail.getTo().equals(userEmail)) {
//                 mail.setDeletedByReceiver(true);
//                 mailRepository.save(mail);
//             } else if ("sent".equals(folder) && mail.getFrom().equals(userEmail)) {
//                 mail.setDeletedBySender(true);
//                 mailRepository.save(mail);
//             }

//             return ResponseEntity.ok("Mail deleted successfully");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error deleting mail");
//         }
//     }
// }



// package com.example.randommail.controller;

// import com.example.randommail.model.Mail;
// import com.example.randommail.model.User;
// import com.example.randommail.repository.MailRepository;
// import com.example.randommail.repository.UserRepository;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.core.io.InputStreamResource;
// import org.springframework.http.MediaType;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;
// import org.springframework.web.multipart.MultipartFile;

// import java.io.ByteArrayInputStream;
// import java.util.Date;
// import java.util.List;

// @RestController
// @RequestMapping("/api/mail")
// @CrossOrigin(origins = "http://localhost:3000")
// public class MailController {

//     @Autowired
//     private MailRepository mailRepository;

//     @Autowired
//     private UserRepository userRepository;

//     // ------------------- SEND MAIL -------------------
//     @PostMapping("/send")
//     public String sendMail(@RequestBody Mail mail) {
//         mail.setDate(new Date());
//         mailRepository.save(mail);
//         return "Mail Sent";
//     }

//     // ------------------- SEND MAIL WITH ATTACHMENT -------------------
//     @PostMapping(value = "/send-with-attachment", consumes = {"multipart/form-data"})
//     public String sendMailWithAttachment(
//             @RequestPart("mail") Mail mail,
//             @RequestPart(value = "file", required = false) MultipartFile file
//     ) {
//         try {
//             mail.setDate(new Date());

//             if (file != null && !file.isEmpty()) {
//                 mail.setAttachmentName(file.getOriginalFilename());
//                 mail.setAttachmentType(file.getContentType());
//                 mail.setAttachment(file.getBytes());
//             }

//             mailRepository.save(mail);
//             return "Mail Sent with Attachment";
//         } catch (Exception e) {
//             e.printStackTrace();
//             return "Error sending mail";
//         }
//     }

//     // ------------------- INBOX -------------------
//     @GetMapping("/inbox/{email}")
//     public List<Mail> getInbox(@PathVariable String email) {
//         return mailRepository.findByToAndDeletedByReceiverFalseOrderByDateDesc(email);
//     }

//     // ------------------- SENT -------------------
//     @GetMapping("/sent/{email}")
//     public List<Mail> getSent(@PathVariable String email) {
//         return mailRepository.findByFromOrderByDateDesc(email);
//     }

//     // ------------------- TRASH -------------------
//     @GetMapping("/trash/{email}")
//     public List<Mail> getTrash(@PathVariable String email) {
//         List<Mail> inboxTrash = mailRepository.findByToAndDeletedByReceiverTrueOrderByDateDesc(email);
//         List<Mail> sentTrash = mailRepository.findByFromAndDeletedBySenderTrueOrderByDateDesc(email);
//         inboxTrash.addAll(sentTrash);
//         inboxTrash.sort((a, b) -> b.getDate().compareTo(a.getDate()));
//         return inboxTrash;
//     }

//     // ------------------- RESTORE MAIL -------------------
//     @PutMapping("/restore/{id}/{userEmail}")
//     public ResponseEntity<String> restoreMail(@PathVariable String id, @PathVariable String userEmail) {
//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if (mail.getTo().equals(userEmail) && mail.isDeletedByReceiver()) {
//                 mail.setDeletedByReceiver(false);
//                 mailRepository.save(mail);
//             } else if (mail.getFrom().equals(userEmail) && mail.isDeletedBySender()) {
//                 mail.setDeletedBySender(false);
//                 mailRepository.save(mail);
//             }
//             return ResponseEntity.ok("Mail restored successfully");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error restoring mail");
//         }
//     }

//     // ------------------- PERMANENT DELETE -------------------
//     @DeleteMapping("/trash-delete/{id}/{userEmail}")
//     public ResponseEntity<String> permanentDelete(@PathVariable String id, @PathVariable String userEmail) {
//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if ((mail.getTo().equals(userEmail) && mail.isDeletedByReceiver()) ||
//                 (mail.getFrom().equals(userEmail) && mail.isDeletedBySender())) {
//                 mailRepository.deleteById(id);
//             }
//             return ResponseEntity.ok("Mail permanently deleted");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error deleting mail");
//         }
//     }

//     // ------------------- ATTACHMENT DOWNLOAD -------------------
//     @GetMapping("/attachment/{id}")
//     public ResponseEntity<?> downloadAttachment(@PathVariable String id) {
//         try {
//             Mail mail = mailRepository.findById(id).orElse(null);
//             if (mail == null || mail.getAttachment() == null) return ResponseEntity.notFound().build();

//             InputStreamResource resource = new InputStreamResource(new ByteArrayInputStream(mail.getAttachment()));

//             return ResponseEntity.ok()
//                     .header("X-Filename", mail.getAttachmentName())
//                     .contentType(MediaType.parseMediaType(mail.getAttachmentType()))
//                     .body(resource);
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error downloading attachment");
//         }
//     }

//     // ------------------- MARK AS READ -------------------
//     @PutMapping("/mark-read/{id}")
//     public void markAsRead(@PathVariable String id) {
//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail != null) {
//             mail.setRead(true);
//             mailRepository.save(mail);
//         }
//     }

//     // ------------------- DELETE MAIL (move to trash) -------------------
//     @DeleteMapping("/delete/{id}/{folder}/{userEmail}")
//     public ResponseEntity<String> deleteMail(@PathVariable String id,
//                                              @PathVariable String folder,
//                                              @PathVariable String userEmail) {
//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if ("inbox".equals(folder) && mail.getTo().equals(userEmail)) {
//                 mail.setDeletedByReceiver(true);
//                 mailRepository.save(mail);
//             } else if ("sent".equals(folder) && mail.getFrom().equals(userEmail)) {
//                 mail.setDeletedBySender(true);
//                 mailRepository.save(mail);
//             }
//             return ResponseEntity.ok("Mail deleted successfully");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error deleting mail");
//         }
//     }

//     // ------------------- CHECK IF USER EXISTS -------------------
//     @GetMapping("/check-user/{email}")
//     public ResponseEntity<?> checkUserExists(@PathVariable String email) {
//         boolean exists = userRepository.existsByEmail(email);
//         return ResponseEntity.ok("{\"exists\": " + exists + "}");
//     }
// }



// package com.example.randommail.controller;

// import com.example.randommail.model.Mail;
// import com.example.randommail.repository.MailRepository;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.core.io.InputStreamResource;
// import org.springframework.http.MediaType;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;
// import org.springframework.web.multipart.MultipartFile;

// import java.io.ByteArrayInputStream;
// import java.util.Date;
// import java.util.List;

// @RestController
// @RequestMapping("/api/mail")
// @CrossOrigin(origins = "http://localhost:3000")
// public class MailController {

//     @Autowired
//     private MailRepository mailRepository;

//     // -----------------------------------
//     // SEND MAIL (WITHOUT ATTACHMENT)
//     // -----------------------------------
//     @PostMapping("/send")
//     public String sendMail(@RequestBody Mail mail) {
//         mail.setDate(new Date());
//         mailRepository.save(mail);
//         return "Mail Sent";
//     }

//     // -----------------------------------
//     // SEND MAIL WITH ATTACHMENT
//     // -----------------------------------
//     @PostMapping(value = "/send-with-attachment", consumes = {"multipart/form-data"})
//     public String sendMailWithAttachment(
//             @RequestPart("mail") Mail mail,
//             @RequestPart(value = "file", required = false) MultipartFile file
//     ) {
//         try {
//             mail.setDate(new Date());

//             if (file != null && !file.isEmpty()) {
//                 mail.setAttachmentName(file.getOriginalFilename());
//                 mail.setAttachmentType(file.getContentType());
//                 mail.setAttachment(file.getBytes());
//             }

//             mailRepository.save(mail);
//             return "Mail Sent with Attachment";
//         } catch (Exception e) {
//             e.printStackTrace();
//             return "Error sending mail";
//         }
//     }

//     // -----------------------------------
//     // INBOX (exclude deleted)
//     // -----------------------------------
//     @GetMapping("/inbox/{email}")
//     public List<Mail> getInbox(@PathVariable String email) {
//         return mailRepository.findByToAndDeletedByReceiverFalseOrderByDateDesc(email);
//     }

//     // -----------------------------------
//     // SENT MAILS (latest first)
//     // -----------------------------------
//     @GetMapping("/sent/{email}")
//     public List<Mail> getSent(@PathVariable String email) {
//         return mailRepository.findByFromOrderByDateDesc(email);
//     }

//     // -----------------------------------
//     // TRASH MAILS
//     // -----------------------------------
//     @GetMapping("/trash/{email}")
//     public List<Mail> getTrash(@PathVariable String email) {
//         // Mails deleted by receiver (inbox)
//         List<Mail> inboxTrash = mailRepository.findByToAndDeletedByReceiverTrueOrderByDateDesc(email);
//         // Mails deleted by sender (sent)
//         List<Mail> sentTrash = mailRepository.findByFromAndDeletedBySenderTrueOrderByDateDesc(email);
//         // Combine both
//         inboxTrash.addAll(sentTrash);
//         // Sort combined list by date descending
//         inboxTrash.sort((a, b) -> b.getDate().compareTo(a.getDate()));
//         return inboxTrash;
//     }

//     // -----------------------------------
//     // RESTORE MAIL FROM TRASH
//     // -----------------------------------
//     @PutMapping("/restore/{id}/{userEmail}")
//     public ResponseEntity<String> restoreMail(
//             @PathVariable String id,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if (userEmail.equalsIgnoreCase(mail.getTo()) && mail.isDeletedByReceiver()) {
//                 mail.setDeletedByReceiver(false);
//                 mailRepository.save(mail);
//             } else if (userEmail.equalsIgnoreCase(mail.getFrom()) && mail.isDeletedBySender()) {
//                 mail.setDeletedBySender(false);
//                 mailRepository.save(mail);
//             }
//             return ResponseEntity.ok("Mail restored successfully");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error restoring mail");
//         }
//     }

//     // -----------------------------------
//     // PERMANENT DELETE FROM TRASH
//     // -----------------------------------
//     @DeleteMapping("/trash-delete/{id}/{userEmail}")
//     public ResponseEntity<String> permanentDelete(
//             @PathVariable String id,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if ((userEmail.equalsIgnoreCase(mail.getTo()) && mail.isDeletedByReceiver()) ||
//                 (userEmail.equalsIgnoreCase(mail.getFrom()) && mail.isDeletedBySender())) {
//                 mailRepository.deleteById(id);
//             }
//             return ResponseEntity.ok("Mail permanently deleted");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error deleting mail");
//         }
//     }

//     // -----------------------------------
//     // DOWNLOAD ATTACHMENT
//     // -----------------------------------
//     @GetMapping("/attachment/{id}")
//     public ResponseEntity<?> downloadAttachment(@PathVariable String id) {
//         try {
//             Mail mail = mailRepository.findById(id).orElse(null);
//             if (mail == null || mail.getAttachment() == null) {
//                 return ResponseEntity.notFound().build();
//             }

//             InputStreamResource resource =
//                     new InputStreamResource(new ByteArrayInputStream(mail.getAttachment()));

//             return ResponseEntity.ok()
//                     .header("X-Filename", mail.getAttachmentName())
//                     .contentType(MediaType.parseMediaType(mail.getAttachmentType()))
//                     .body(resource);

//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error downloading attachment");
//         }
//     }

//     // -----------------------------------
//     // MARK MAIL AS READ
//     // -----------------------------------
//     @PutMapping("/mark-read/{id}")
//     public void markAsRead(@PathVariable String id) {
//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail != null) {
//             mail.setRead(true);
//             mailRepository.save(mail);
//         }
//     }

//     // -----------------------------------
//     // DELETE MAIL (Move to Trash)
//     // -----------------------------------
//     @DeleteMapping("/delete/{id}/{folder}/{userEmail}")
//     public ResponseEntity<String> deleteMail(
//             @PathVariable String id,
//             @PathVariable String folder,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             folder = folder.trim().toLowerCase();
//             userEmail = userEmail.trim();

//             if ("inbox".equals(folder) && userEmail.equalsIgnoreCase(mail.getTo())) {
//                 mail.setDeletedByReceiver(true);
//                 mailRepository.save(mail);
//             } else if ("sent".equals(folder) && userEmail.equalsIgnoreCase(mail.getFrom())) {
//                 mail.setDeletedBySender(true);
//                 mailRepository.save(mail);
//             } else {
//                 return ResponseEntity.badRequest().body("Invalid folder or user email mismatch");
//             }

//             return ResponseEntity.ok("Mail deleted successfully");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error deleting mail");
//         }
//     }
// }


// package com.example.randommail.controller;

// import com.example.randommail.model.Mail;
// import com.example.randommail.repository.MailRepository;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.core.io.InputStreamResource;
// import org.springframework.http.MediaType;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;
// import org.springframework.web.multipart.MultipartFile;

// import java.io.ByteArrayInputStream;
// import java.util.Date;
// import java.util.List;

// @RestController
// @RequestMapping("/api/mail")
// @CrossOrigin(origins = "http://localhost:3000")
// public class MailController {

//     @Autowired
//     private MailRepository mailRepository;

//     // -----------------------------------
//     // SEND MAIL (WITHOUT ATTACHMENT)
//     // -----------------------------------
//     @PostMapping("/send")
//     public String sendMail(@RequestBody Mail mail) {
//         mail.setDate(new Date());
//         mailRepository.save(mail);
//         return "Mail Sent";
//     }

//     // -----------------------------------
//     // SEND MAIL WITH ATTACHMENT
//     // -----------------------------------
//     @PostMapping(value = "/send-with-attachment", consumes = {"multipart/form-data"})
//     public String sendMailWithAttachment(
//             @RequestPart("mail") Mail mail,
//             @RequestPart(value = "file", required = false) MultipartFile file
//     ) {
//         try {
//             mail.setDate(new Date());
//             if (file != null && !file.isEmpty()) {
//                 mail.setAttachmentName(file.getOriginalFilename());
//                 mail.setAttachmentType(file.getContentType());
//                 mail.setAttachment(file.getBytes());
//             }
//             mailRepository.save(mail);
//             return "Mail Sent with Attachment";
//         } catch (Exception e) {
//             e.printStackTrace();
//             return "Error sending mail";
//         }
//     }

//     // -----------------------------------
//     // CHECK IF USER EXISTS (for sending mail)
//     // -----------------------------------
//     @GetMapping("/check-user/{email}")
//     public ResponseEntity<?> checkUserExists(@PathVariable String email) {
//         boolean exists = mailRepository.existsByTo(email) || mailRepository.existsByFrom(email);
//         return ResponseEntity.ok().body(new java.util.HashMap<String, Boolean>() {{
//             put("exists", exists);
//         }});
//     }

//     // -----------------------------------
//     // INBOX (exclude deleted)
//     // -----------------------------------
//     @GetMapping("/inbox/{email}")
//     public List<Mail> getInbox(@PathVariable String email) {
//         return mailRepository.findByToAndDeletedByReceiverFalseOrderByDateDesc(email);
//     }

//     // -----------------------------------
//     // SENT MAILS (latest first)
//     // -----------------------------------
//     @GetMapping("/sent/{email}")
//     public List<Mail> getSent(@PathVariable String email) {
//         return mailRepository.findByFromOrderByDateDesc(email);
//     }

//     // -----------------------------------
//     // TRASH MAILS
//     // -----------------------------------
//     @GetMapping("/trash/{email}")
//     public List<Mail> getTrash(@PathVariable String email) {
//         List<Mail> inboxTrash = mailRepository.findByToAndDeletedByReceiverTrueOrderByDateDesc(email);
//         List<Mail> sentTrash = mailRepository.findByFromAndDeletedBySenderTrueOrderByDateDesc(email);
//         inboxTrash.addAll(sentTrash);
//         inboxTrash.sort((a, b) -> b.getDate().compareTo(a.getDate()));
//         return inboxTrash;
//     }

//     // -----------------------------------
//     // RESTORE MAIL FROM TRASH
//     // -----------------------------------
//     @PutMapping("/restore/{id}/{userEmail}")
//     public ResponseEntity<String> restoreMail(
//             @PathVariable String id,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if (mail.getTo().equalsIgnoreCase(userEmail) && mail.isDeletedByReceiver()) {
//                 mail.setDeletedByReceiver(false);
//                 mailRepository.save(mail);
//             } else if (mail.getFrom().equalsIgnoreCase(userEmail) && mail.isDeletedBySender()) {
//                 mail.setDeletedBySender(false);
//                 mailRepository.save(mail);
//             }
//             return ResponseEntity.ok("Mail restored successfully");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error restoring mail");
//         }
//     }

//     // -----------------------------------
//     // PERMANENT DELETE FROM TRASH
//     // -----------------------------------
//     @DeleteMapping("/trash-delete/{id}/{userEmail}")
//     public ResponseEntity<String> permanentDelete(
//             @PathVariable String id,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if ((mail.getTo().equalsIgnoreCase(userEmail) && mail.isDeletedByReceiver()) ||
//                 (mail.getFrom().equalsIgnoreCase(userEmail) && mail.isDeletedBySender())) {
//                 mailRepository.deleteById(id);
//             }
//             return ResponseEntity.ok("Mail permanently deleted");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error deleting mail");
//         }
//     }

//     // -----------------------------------
//     // DOWNLOAD ATTACHMENT
//     // -----------------------------------
//     @GetMapping("/attachment/{id}")
//     public ResponseEntity<?> downloadAttachment(@PathVariable String id) {
//         try {
//             Mail mail = mailRepository.findById(id).orElse(null);
//             if (mail == null || mail.getAttachment() == null) return ResponseEntity.notFound().build();

//             InputStreamResource resource = new InputStreamResource(new ByteArrayInputStream(mail.getAttachment()));
//             return ResponseEntity.ok()
//                     .header("X-Filename", mail.getAttachmentName())
//                     .contentType(MediaType.parseMediaType(mail.getAttachmentType()))
//                     .body(resource);

//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error downloading attachment");
//         }
//     }

//     // -----------------------------------
//     // MARK MAIL AS READ
//     // -----------------------------------
//     @PutMapping("/mark-read/{id}")
//     public void markAsRead(@PathVariable String id) {
//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail != null) {
//             mail.setRead(true);
//             mailRepository.save(mail);
//         }
//     }

//     // -----------------------------------
//     // DELETE MAIL (MOVE TO TRASH)
//     // -----------------------------------
//     @DeleteMapping("/delete/{id}/{folder}/{userEmail}")
//     public ResponseEntity<String> deleteMail(
//             @PathVariable String id,
//             @PathVariable String folder,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             folder = folder.toLowerCase().trim();
//             userEmail = userEmail.trim();

//             if ("inbox".equals(folder) && userEmail.equalsIgnoreCase(mail.getTo())) {
//                 mail.setDeletedByReceiver(true);
//                 mailRepository.save(mail);
//             } else if ("sent".equals(folder) && userEmail.equalsIgnoreCase(mail.getFrom())) {
//                 mail.setDeletedBySender(true);
//                 mailRepository.save(mail);
//             } else {
//                 return ResponseEntity.badRequest().body("Invalid folder or user mismatch");
//             }

//             return ResponseEntity.ok("Mail deleted successfully");
//         } catch (Exception e) {
//             e.printStackTrace();
//             return ResponseEntity.badRequest().body("Error deleting mail");
//         }
//     }
// }


// package com.example.randommail.controller;

// import com.example.randommail.model.Mail;
// import com.example.randommail.repository.MailRepository;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.core.io.InputStreamResource;
// import org.springframework.http.MediaType;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;
// import org.springframework.web.multipart.MultipartFile;

// import java.io.ByteArrayInputStream;
// import java.util.Date;
// import java.util.List;

// @RestController
// @RequestMapping("/api/mail")
// @CrossOrigin(origins = "http://localhost:3000")
// public class MailController {

//     @Autowired
//     private MailRepository mailRepository;

//     // -------------------- SEND MAIL --------------------
//     @PostMapping("/send")
//     public String sendMail(@RequestBody Mail mail) {
//         mail.setDate(new Date());
//         mailRepository.save(mail);
//         return "Mail Sent";
//     }

//     // -------------------- SEND MAIL WITH ATTACHMENT --------------------
//     @PostMapping(value = "/send-with-attachment", consumes = {"multipart/form-data"})
//     public String sendMailWithAttachment(
//             @RequestPart("mail") Mail mail,
//             @RequestPart(value = "file", required = false) MultipartFile file
//     ) {
//         try {
//             mail.setDate(new Date());

//             if (file != null && !file.isEmpty()) {
//                 mail.setAttachmentName(file.getOriginalFilename());
//                 mail.setAttachmentType(file.getContentType());
//                 mail.setAttachment(file.getBytes());
//             }

//             mailRepository.save(mail);
//             return "Mail Sent with Attachment";
//         } catch (Exception e) {
//             e.printStackTrace();
//             return "Error sending mail";
//         }
//     }

//     // -------------------- CHECK IF USER EXISTS --------------------
//     @GetMapping("/check-user/{email}")
//     public ResponseEntity<?> checkUserExists(@PathVariable String email) {
//         boolean exists = mailRepository.existsByFrom(email) || mailRepository.existsByTo(email);
//         return ResponseEntity.ok().body("{\"exists\":" + exists + "}");
//     }

//     // -------------------- INBOX --------------------
//     @GetMapping("/inbox/{email}")
//     public List<Mail> getInbox(@PathVariable String email) {
//         return mailRepository.findByToAndDeletedByReceiverFalseOrderByDateDesc(email);
//     }

//     // -------------------- SENT --------------------
//     @GetMapping("/sent/{email}")
//     public List<Mail> getSent(@PathVariable String email) {
//         return mailRepository.findByFromOrderByDateDesc(email);
//     }

//     // -------------------- TRASH --------------------
//     @GetMapping("/trash/{email}")
//     public List<Mail> getTrash(@PathVariable String email) {
//         List<Mail> inboxTrash = mailRepository.findByToAndDeletedByReceiverTrueOrderByDateDesc(email);
//         List<Mail> sentTrash = mailRepository.findByFromAndDeletedBySenderTrueOrderByDateDesc(email);
//         inboxTrash.addAll(sentTrash);
//         inboxTrash.sort((a, b) -> b.getDate().compareTo(a.getDate()));
//         return inboxTrash;
//     }

//     // -------------------- RESTORE FROM TRASH --------------------
//     @PutMapping("/restore/{id}/{userEmail}")
//     public ResponseEntity<String> restoreMail(@PathVariable String id, @PathVariable String userEmail) {
//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if (mail.getTo().equals(userEmail) && mail.isDeletedByReceiver()) {
//                 mail.setDeletedByReceiver(false);
//                 mailRepository.save(mail);
//             } else if (mail.getFrom().equals(userEmail) && mail.isDeletedBySender()) {
//                 mail.setDeletedBySender(false);
//                 mailRepository.save(mail);
//             }
//             return ResponseEntity.ok("Mail restored successfully");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error restoring mail");
//         }
//     }

//     // -------------------- PERMANENT DELETE --------------------
//     @DeleteMapping("/trash-delete/{id}/{userEmail}")
//     public ResponseEntity<String> permanentDelete(@PathVariable String id, @PathVariable String userEmail) {
//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if ((mail.getTo().equals(userEmail) && mail.isDeletedByReceiver()) ||
//                     (mail.getFrom().equals(userEmail) && mail.isDeletedBySender())) {
//                 mailRepository.deleteById(id);
//             }
//             return ResponseEntity.ok("Mail permanently deleted");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error deleting mail");
//         }
//     }

//     // -------------------- DOWNLOAD ATTACHMENT --------------------
//     @GetMapping("/attachment/{id}")
//     public ResponseEntity<?> downloadAttachment(@PathVariable String id) {
//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null || mail.getAttachment() == null) return ResponseEntity.notFound().build();

//         InputStreamResource resource = new InputStreamResource(new ByteArrayInputStream(mail.getAttachment()));
//         return ResponseEntity.ok()
//                 .header("X-Filename", mail.getAttachmentName())
//                 .contentType(MediaType.parseMediaType(mail.getAttachmentType()))
//                 .body(resource);
//     }

//     // -------------------- MARK MAIL AS READ --------------------
//     @PutMapping("/mark-read/{id}")
//     public void markAsRead(@PathVariable String id) {
//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail != null) {
//             mail.setRead(true);
//             mailRepository.save(mail);
//         }
//     }

//     // -------------------- DELETE MAIL (INBOX / SENT) --------------------
//     @DeleteMapping("/delete/{id}/{folder}/{userEmail}")
//     public ResponseEntity<String> deleteMail(@PathVariable String id, @PathVariable String folder, @PathVariable String userEmail) {
//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if ("inbox".equals(folder) && mail.getTo().equals(userEmail)) {
//                 mail.setDeletedByReceiver(true);
//                 mailRepository.save(mail);
//             } else if ("sent".equals(folder) && mail.getFrom().equals(userEmail)) {
//                 mail.setDeletedBySender(true);
//                 mailRepository.save(mail);
//             }
//             return ResponseEntity.ok("Mail deleted successfully");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error deleting mail");
//         }
//     }
// }



// package com.example.randommail.controller;

// import com.example.randommail.model.Mail;
// import com.example.randommail.repository.MailRepository;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.core.io.InputStreamResource;
// import org.springframework.http.MediaType;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;
// import org.springframework.web.multipart.MultipartFile;

// import java.io.ByteArrayInputStream;
// import java.util.Date;
// import java.util.List;

// @RestController
// @RequestMapping("/api/mail")
// @CrossOrigin(origins = "http://localhost:3000")
// public class MailController {

//     @Autowired
//     private MailRepository mailRepository;

//     // ------------------ SEND MAIL WITHOUT ATTACHMENT ------------------
//     @PostMapping("/send")
//     public String sendMail(@RequestBody Mail mail) {
//         if (mail.getDate() == null) mail.setDate(new Date());
//         mailRepository.save(mail);
//         return "Mail Sent";
//     }

//     // ------------------ SEND MAIL WITH ATTACHMENT ------------------
//     @PostMapping(value = "/send-with-attachment", consumes = {"multipart/form-data"})
//     public String sendMailWithAttachment(
//             @RequestPart("mail") Mail mail,
//             @RequestPart(value = "file", required = false) MultipartFile file
//     ) {
//         try {
//             if (mail.getDate() == null) mail.setDate(new Date());

//             if (file != null && !file.isEmpty()) {
//                 mail.setAttachmentName(file.getOriginalFilename());
//                 mail.setAttachmentType(file.getContentType());
//                 mail.setAttachment(file.getBytes());
//             }

//             mailRepository.save(mail);
//             return "Mail Sent with Attachment";
//         } catch (Exception e) {
//             e.printStackTrace();
//             return "Error sending mail";
//         }
//     }

//     // ------------------ CHECK USER EXISTS ------------------
//     @GetMapping("/check-user/{email}")
//     public ResponseEntity<?> checkUser(@PathVariable String email) {
//         boolean exists = mailRepository.existsByTo(email) || mailRepository.existsByFrom(email);
//         return ResponseEntity.ok().body("{\"exists\": " + exists + "}");
//     }

//     // ------------------ INBOX ------------------
//     @GetMapping("/inbox/{email}")
//     public List<Mail> getInbox(@PathVariable String email) {
//         List<Mail> inbox = mailRepository.findByToAndDeletedByReceiverFalseOrderByDateDesc(email);
//         inbox.removeIf(mail -> mail.getDate() == null); // remove any null dates
//         return inbox;
//     }

//     // ------------------ SENT ------------------
//     @GetMapping("/sent/{email}")
//     public List<Mail> getSent(@PathVariable String email) {
//         List<Mail> sent = mailRepository.findByFromOrderByDateDesc(email);
//         sent.removeIf(mail -> mail.getDate() == null);
//         return sent;
//     }

//     // ------------------ TRASH ------------------
//     @GetMapping("/trash/{email}")
//     public List<Mail> getTrash(@PathVariable String email) {
//         List<Mail> inboxTrash = mailRepository.findByToAndDeletedByReceiverTrueOrderByDateDesc(email);
//         List<Mail> sentTrash = mailRepository.findByFromAndDeletedBySenderTrueOrderByDateDesc(email);
//         inboxTrash.addAll(sentTrash);

//         // remove mails with null date
//         inboxTrash.removeIf(mail -> mail.getDate() == null);

//         // sort by date descending
//         inboxTrash.sort((a, b) -> b.getDate().compareTo(a.getDate()));
//         return inboxTrash;
//     }

//     // ------------------ RESTORE MAIL FROM TRASH ------------------
//     @PutMapping("/restore/{id}/{userEmail}")
//     public ResponseEntity<String> restoreMail(@PathVariable String id, @PathVariable String userEmail) {
//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if (mail.getTo().equals(userEmail) && mail.isDeletedByReceiver()) {
//                 mail.setDeletedByReceiver(false);
//             } else if (mail.getFrom().equals(userEmail) && mail.isDeletedBySender()) {
//                 mail.setDeletedBySender(false);
//             }
//             mailRepository.save(mail);
//             return ResponseEntity.ok("Mail restored successfully");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error restoring mail");
//         }
//     }

//     // ------------------ PERMANENT DELETE FROM TRASH ------------------
//     @DeleteMapping("/trash-delete/{id}/{userEmail}")
//     public ResponseEntity<String> permanentDelete(@PathVariable String id, @PathVariable String userEmail) {
//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if ((mail.getTo().equals(userEmail) && mail.isDeletedByReceiver()) ||
//                 (mail.getFrom().equals(userEmail) && mail.isDeletedBySender())) {
//                 mailRepository.deleteById(id);
//             }
//             return ResponseEntity.ok("Mail permanently deleted");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error deleting mail");
//         }
//     }

//     // ------------------ DOWNLOAD ATTACHMENT ------------------
//     @GetMapping("/attachment/{id}")
//     public ResponseEntity<?> downloadAttachment(@PathVariable String id) {
//         try {
//             Mail mail = mailRepository.findById(id).orElse(null);
//             if (mail == null || mail.getAttachment() == null) return ResponseEntity.notFound().build();

//             InputStreamResource resource = new InputStreamResource(new ByteArrayInputStream(mail.getAttachment()));
//             return ResponseEntity.ok()
//                     .header("X-Filename", mail.getAttachmentName())
//                     .contentType(MediaType.parseMediaType(mail.getAttachmentType()))
//                     .body(resource);
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error downloading attachment");
//         }
//     }

//     // ------------------ MARK MAIL AS READ ------------------
//     @PutMapping("/mark-read/{id}")
//     public void markAsRead(@PathVariable String id) {
//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail != null) {
//             mail.setRead(true);
//             mailRepository.save(mail);
//         }
//     }

//     // ------------------ DELETE MAIL (MOVE TO TRASH) ------------------
//     @DeleteMapping("/delete/{id}/{folder}/{userEmail}")
//     public ResponseEntity<String> deleteMail(@PathVariable String id,
//                                              @PathVariable String folder,
//                                              @PathVariable String userEmail) {
//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if ("inbox".equals(folder) && mail.getTo().equals(userEmail)) {
//                 mail.setDeletedByReceiver(true);
//             } else if ("sent".equals(folder) && mail.getFrom().equals(userEmail)) {
//                 mail.setDeletedBySender(true);
//             }
//             mailRepository.save(mail);
//             return ResponseEntity.ok("Mail moved to trash successfully");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error deleting mail");
//         }
//     }
// }


// package com.example.randommail.controller;

// import com.example.randommail.model.Mail;
// import com.example.randommail.repository.MailRepository;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.core.io.InputStreamResource;
// import org.springframework.http.MediaType;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;
// import org.springframework.web.multipart.MultipartFile;

// import java.io.ByteArrayInputStream;
// import java.util.Date;
// import java.util.List;

// @RestController
// @RequestMapping("/api/mail")
// @CrossOrigin(origins = "http://localhost:3000")
// public class MailController {

//     @Autowired
//     private MailRepository mailRepository;

//     // ---------------- SEND MAIL (WITHOUT ATTACHMENT) ----------------
//     @PostMapping("/send")
//     public String sendMail(@RequestBody Mail mail) {
//         mail.setDate(new Date());
//         mailRepository.save(mail);
//         return "Mail Sent";
//     }

//     // ---------------- SEND MAIL WITH ATTACHMENT ----------------
//     @PostMapping(value = "/send-with-attachment", consumes = {"multipart/form-data"})
//     public String sendMailWithAttachment(
//             @RequestPart("mail") Mail mail,
//             @RequestPart(value = "file", required = false) MultipartFile file
//     ) {
//         try {
//             mail.setDate(new Date());
//             if (file != null && !file.isEmpty()) {
//                 mail.setAttachmentName(file.getOriginalFilename());
//                 mail.setAttachmentType(file.getContentType());
//                 mail.setAttachment(file.getBytes());
//             }
//             mailRepository.save(mail);
//             return "Mail Sent with Attachment";
//         } catch (Exception e) {
//             e.printStackTrace();
//             return "Error sending mail";
//         }
//     }

//     // ---------------- INBOX (exclude deleted by receiver) ----------------
//     @GetMapping("/inbox/{email}")
//     public List<Mail> getInbox(@PathVariable String email) {
//         List<Mail> inbox = mailRepository.findByToAndDeletedByReceiverFalseOrderByDateDesc(email);
//         inbox.removeIf(mail -> mail.getDate() == null);
//         return inbox;
//     }

//     // ---------------- SENT MAILS (exclude deleted by sender) ----------------
//     @GetMapping("/sent/{email}")
//     public List<Mail> getSent(@PathVariable String email) {
//         List<Mail> sent = mailRepository.findByFromAndDeletedBySenderFalseOrderByDateDesc(email);
//         sent.removeIf(mail -> mail.getDate() == null);
//         return sent;
//     }

//     // ---------------- TRASH MAILS ----------------
//     @GetMapping("/trash/{email}")
//     public List<Mail> getTrash(@PathVariable String email) {
//         List<Mail> inboxTrash = mailRepository.findByToAndDeletedByReceiverTrueOrderByDateDesc(email);
//         List<Mail> sentTrash = mailRepository.findByFromAndDeletedBySenderTrueOrderByDateDesc(email);

//         inboxTrash.addAll(sentTrash);
//         inboxTrash.removeIf(mail -> mail.getDate() == null);
//         inboxTrash.sort((a, b) -> b.getDate().compareTo(a.getDate()));

//         return inboxTrash;
//     }

//     // ---------------- RESTORE MAIL FROM TRASH ----------------
//     @PutMapping("/restore/{id}/{userEmail}")
//     public ResponseEntity<String> restoreMail(
//             @PathVariable String id,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if (mail.getTo().equals(userEmail) && mail.isDeletedByReceiver()) {
//                 mail.setDeletedByReceiver(false);
//             } else if (mail.getFrom().equals(userEmail) && mail.isDeletedBySender()) {
//                 mail.setDeletedBySender(false);
//             }
//             mailRepository.save(mail);
//             return ResponseEntity.ok("Mail restored successfully");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error restoring mail");
//         }
//     }

//     // ---------------- PERMANENT DELETE FROM TRASH ----------------
//     @DeleteMapping("/trash-delete/{id}/{userEmail}")
//     public ResponseEntity<String> permanentDelete(
//             @PathVariable String id,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if ((mail.getTo().equals(userEmail) && mail.isDeletedByReceiver()) ||
//                 (mail.getFrom().equals(userEmail) && mail.isDeletedBySender())) {
//                 mailRepository.deleteById(id);
//             }
//             return ResponseEntity.ok("Mail permanently deleted");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error deleting mail");
//         }
//     }

//     // ---------------- DOWNLOAD ATTACHMENT ----------------
//     @GetMapping("/attachment/{id}")
//     public ResponseEntity<?> downloadAttachment(@PathVariable String id) {
//         try {
//             Mail mail = mailRepository.findById(id).orElse(null);
//             if (mail == null || mail.getAttachment() == null) {
//                 return ResponseEntity.notFound().build();
//             }

//             InputStreamResource resource =
//                     new InputStreamResource(new ByteArrayInputStream(mail.getAttachment()));

//             return ResponseEntity.ok()
//                     .header("X-Filename", mail.getAttachmentName())
//                     .contentType(MediaType.parseMediaType(mail.getAttachmentType()))
//                     .body(resource);

//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error downloading attachment");
//         }
//     }

//     // ---------------- MARK MAIL AS READ ----------------
//     @PutMapping("/mark-read/{id}")
//     public void markAsRead(@PathVariable String id) {
//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail != null) {
//             mail.setRead(true);
//             mailRepository.save(mail);
//         }
//     }

//     // ---------------- DELETE MAIL ----------------
//     @DeleteMapping("/delete/{id}/{folder}/{userEmail}")
//     public ResponseEntity<String> deleteMail(
//             @PathVariable String id,
//             @PathVariable String folder,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if ("inbox".equals(folder) && mail.getTo().equals(userEmail)) {
//                 mail.setDeletedByReceiver(true);
//             } else if ("sent".equals(folder) && mail.getFrom().equals(userEmail)) {
//                 mail.setDeletedBySender(true);
//             }
//             mailRepository.save(mail);
//             return ResponseEntity.ok("Mail deleted successfully");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error deleting mail");
//         }
//     }

//     // ---------------- CHECK IF USER EXISTS ----------------
//     @GetMapping("/check-user/{email}")
//     public ResponseEntity<?> checkUserExists(@PathVariable String email) {
//         boolean inboxExists = mailRepository.existsByTo(email);
//         boolean sentExists = mailRepository.existsByFrom(email);
//         boolean exists = inboxExists || sentExists;
//         return ResponseEntity.ok().body("{\"exists\":" + exists + "}");
//     }
// }



// package com.example.randommail.controller;

// import com.example.randommail.model.Mail;
// import com.example.randommail.repository.MailRepository;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.core.io.InputStreamResource;
// import org.springframework.http.MediaType;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;
// import org.springframework.web.multipart.MultipartFile;

// import java.io.ByteArrayInputStream;
// import java.util.Date;
// import java.util.List;

// @RestController
// @RequestMapping("/api/mail")
// @CrossOrigin(origins = "http://localhost:3000")
// public class MailController {

//     @Autowired
//     private MailRepository mailRepository;

//     // ---------------- SEND MAIL (WITHOUT ATTACHMENT) ----------------
//     @PostMapping("/send")
//     public String sendMail(@RequestBody Mail mail) {
//         mail.setDate(new Date());
//         mailRepository.save(mail);
//         return "Mail Sent";
//     }

//     // ---------------- SEND MAIL WITH ATTACHMENT ----------------
//     @PostMapping(value = "/send-with-attachment", consumes = {"multipart/form-data"})
//     public String sendMailWithAttachment(
//             @RequestPart("mail") Mail mail,
//             @RequestPart(value = "file", required = false) MultipartFile file
//     ) {
//         try {
//             mail.setDate(new Date());
//             if (file != null && !file.isEmpty()) {
//                 mail.setAttachmentName(file.getOriginalFilename();
//                 mail.setAttachmentType(file.getContentType());
//                 mail.setAttachment(file.getBytes());
//             }
//             mailRepository.save(mail);
//             return "Mail Sent with Attachment";
//         } catch (Exception e) {
//             e.printStackTrace();
//             return "Error sending mail";
//         }
//     }

//     // -------------------- SEND VOICE MAIL --------------------
//     @PostMapping(value = "/send-voice", consumes = {"multipart/form-data"})
//     public String sendVoiceMail(
//             @RequestPart("mail") Mail mail,
//             @RequestPart("voice") MultipartFile voiceFile
//     ) {
//         try {
//             mail.setDate(new Date());
//             mail.setVoiceMail(true);  // mark as voice mail
//             mail.setVoiceName(voiceFile.getOriginalFilename());
//             mail.setVoiceType(voiceFile.getContentType());
//             mail.setVoiceData(voiceFile.getBytes());

//             mailRepository.save(mail);
//             return "Voice Mail Sent";
//         } catch (Exception e) {
//             e.printStackTrace();
//             return "Error sending voice mail";
//         }
//     }

//     // -------------------- GET INBOX (NORMAL MAIL) --------------------
//     @GetMapping("/inbox/{email}")
//     public List<Mail> getInbox(@PathVariable String email) {
//         List<Mail> inbox = mailRepository.findByToAndDeletedByReceiverFalseOrderByDateDesc(email);
//         inbox.removeIf(mail -> mail.getDate() == null);
//         return inbox;
//     }

//     // -------------------- GET SENT MAILS (NORMAL MAIL) --------------------
//     @GetMapping("/sent/{email}")
//     public List<Mail> getSent(@PathVariable String email) {
//         List<Mail> sent = mailRepository.findByFromAndDeletedBySenderFalseOrderByDateDesc(email);
//         sent.removeIf(mail -> mail.getDate() == null);
//         return sent;
//     }

//     // -------------------- GET VOICE MAIL INBOX --------------------
//     @GetMapping("/voice/inbox/{email}")
//     public List<Mail> getVoiceInbox(@PathVariable String email) {
//         List<Mail> inbox = mailRepository.findByToAndVoiceMailTrue(email);
//         inbox.removeIf(mail -> mail.getDate() == null);
//         return inbox;
//     }

//     // -------------------- GET VOICE MAIL SENT --------------------
//     @GetMapping("/voice/sent/{email}")
//     public List<Mail> getVoiceSent(@PathVariable String email) {
//         List<Mail> sent = mailRepository.findByFromAndVoiceMailTrue(email);
//         sent.removeIf(mail -> mail.getDate() == null);
//         return sent;
//     }

//     // ---------------- TRASH MAILS ----------------
//     @GetMapping("/trash/{email}")
//     public List<Mail> getTrash(@PathVariable String email) {
//         List<Mail> inboxTrash = mailRepository.findByToAndDeletedByReceiverTrueOrderByDateDesc(email);
//         List<Mail> sentTrash = mailRepository.findByFromAndDeletedBySenderTrueOrderByDateDesc(email);

//         inboxTrash.addAll(sentTrash);
//         inboxTrash.removeIf(mail -> mail.getDate() == null);
//         inboxTrash.sort((a, b) -> b.getDate().compareTo(a.getDate()));

//         return inboxTrash;
//     }

//     // ---------------- RESTORE MAIL FROM TRASH ----------------
//     @PutMapping("/restore/{id}/{userEmail}")
//     public ResponseEntity<String> restoreMail(
//             @PathVariable String id,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if (mail.getTo().equals(userEmail) && mail.isDeletedByReceiver()) {
//                 mail.setDeletedByReceiver(false);
//             } else if (mail.getFrom().equals(userEmail) && mail.isDeletedBySender()) {
//                 mail.setDeletedBySender(false);
//             }
//             mailRepository.save(mail);
//             return ResponseEntity.ok("Mail restored successfully");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error restoring mail");
//         }
//     }

//     // ---------------- PERMANENT DELETE FROM TRASH ----------------
//     @DeleteMapping("/trash-delete/{id}/{userEmail}")
//     public ResponseEntity<String> permanentDelete(
//             @PathVariable String id,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if ((mail.getTo().equals(userEmail) && mail.isDeletedByReceiver()) ||
//                 (mail.getFrom().equals(userEmail) && mail.isDeletedBySender())) {
//                 mailRepository.deleteById(id);
//             }
//             return ResponseEntity.ok("Mail permanently deleted");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error deleting mail");
//         }
//     }

//     // ---------------- DOWNLOAD ATTACHMENT ----------------
//     @GetMapping("/attachment/{id}")
//     public ResponseEntity<?> downloadAttachment(@PathVariable String id) {
//         try {
//             Mail mail = mailRepository.findById(id).orElse(null);
//             if (mail == null || mail.getAttachment() == null) {
//                 return ResponseEntity.notFound().build();
//             }

//             InputStreamResource resource =
//                     new InputStreamResource(new ByteArrayInputStream(mail.getAttachment()));

//             return ResponseEntity.ok()
//                     .header("X-Filename", mail.getAttachmentName())
//                     .contentType(MediaType.parseMediaType(mail.getAttachmentType()))
//                     .body(resource);

//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error downloading attachment");
//         }
//     }

//     // ---------------- DOWNLOAD VOICE MAIL ----------------
//     @GetMapping("/voice/{id}")
//     public ResponseEntity<?> downloadVoice(@PathVariable String id) {
//         try {
//             Mail mail = mailRepository.findById(id).orElse(null);
//             if (mail == null || mail.getVoiceData() == null) {
//                 return ResponseEntity.notFound().build();
//             }

//             InputStreamResource resource =
//                     new InputStreamResource(new ByteArrayInputStream(mail.getVoiceData()));

//             return ResponseEntity.ok()
//                     .header("X-Filename", mail.getVoiceName())
//                     .contentType(MediaType.parseMediaType(mail.getVoiceType()))
//                     .body(resource);

//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error downloading voice mail");
//         }
//     }

//     // ---------------- MARK MAIL AS READ ----------------
//     @PutMapping("/mark-read/{id}")
//     public void markAsRead(@PathVariable String id) {
//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail != null) {
//             mail.setRead(true);
//             mailRepository.save(mail);
//         }
//     }

//     // ---------------- DELETE MAIL ----------------
//     @DeleteMapping("/delete/{id}/{folder}/{userEmail}")
//     public ResponseEntity<String> deleteMail(
//             @PathVariable String id,
//             @PathVariable String folder,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if ("inbox".equals(folder) && mail.getTo().equals(userEmail)) {
//                 mail.setDeletedByReceiver(true);
//             } else if ("sent".equals(folder) && mail.getFrom().equals(userEmail)) {
//                 mail.setDeletedBySender(true);
//             }
//             mailRepository.save(mail);
//             return ResponseEntity.ok("Mail deleted successfully");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error deleting mail");
//         }
//     }

//     // ---------------- CHECK IF USER EXISTS ----------------
//     @GetMapping("/check-user/{email}")
//     public ResponseEntity<?> checkUserExists(@PathVariable String email) {
//         boolean inboxExists = mailRepository.existsByTo(email);
//         boolean sentExists = mailRepository.existsByFrom(email);
//         boolean exists = inboxExists || sentExists;
//         return ResponseEntity.ok().body("{\"exists\":" + exists + "}");
//     }
// }


// package com.example.randommail.controller;

// import com.example.randommail.model.Mail;
// import com.example.randommail.repository.MailRepository;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.core.io.InputStreamResource;
// import org.springframework.http.HttpHeaders;
// import org.springframework.http.MediaType;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;
// import org.springframework.web.multipart.MultipartFile;

// import java.io.ByteArrayInputStream;
// import java.util.Date;
// import java.util.List;

// @RestController
// @RequestMapping("/api/mail")
// @CrossOrigin(origins = "*")
// public class MailController {

//     @Autowired
//     private MailRepository mailRepo;

//     // ========================= SEND MAIL =========================
//     @PostMapping(value = "/send", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
//     public ResponseEntity<?> sendMail(
//             @RequestParam String from,
//             @RequestParam String to,
//             @RequestParam String subject,
//             @RequestParam String body,
//             @RequestParam(required = false) MultipartFile attachment) {

//         try {
//             Mail mail = new Mail();
//             mail.setFrom(from);
//             mail.setTo(to);
//             mail.setSubject(subject);
//             mail.setBody(body);
//             mail.setDate(new Date());
//             mail.setRead(false);
//             mail.setDeletedByReceiver(false);
//             mail.setDeletedBySender(false);

//             if (attachment != null && !attachment.isEmpty()) {
//                 mail.setAttachmentName(attachment.getOriginalFilename());
//                 mail.setAttachmentType(attachment.getContentType());
//                 mail.setAttachmentData(attachment.getBytes());
//             }

//             mailRepo.save(mail);

//             return ResponseEntity.ok("Mail sent successfully!");
//         } catch (Exception e) {
//             return ResponseEntity.status(500).body("Error: " + e.getMessage());
//         }
//     }

//     // ========================= INBOX =========================
//     @GetMapping("/inbox/{email}")
//     public List<Mail> getInbox(@PathVariable String email) {
//         return mailRepo.findByToAndDeletedByReceiverFalseOrderByDateDesc(email);
//     }

//     // ========================= SENT =========================
//     @GetMapping("/sent/{email}")
//     public List<Mail> getSent(@PathVariable String email) {
//         return mailRepo.findByFromOrderByDateDesc(email);
//     }

//     // ========================= TRASH =========================
//     @GetMapping("/trash/{email}")
//     public List<Mail> getTrash(@PathVariable String email) {
//         return mailRepo.findByToAndDeletedByReceiverTrueOrFromAndDeletedBySenderTrue(email, email);
//     }

//     // ========================= MARK AS READ =========================
//     @PutMapping("/mark-read/{mailId}")
//     public ResponseEntity<?> markAsRead(@PathVariable String mailId) {
//         Mail mail = mailRepo.findById(mailId).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         mail.setRead(true);
//         mailRepo.save(mail);
//         return ResponseEntity.ok("Marked as read");
//     }

//     // ========================= DELETE (Move to Trash) =========================
//     @DeleteMapping("/delete/{mailId}/{folder}/{email}")
//     public ResponseEntity<?> deleteMail(
//             @PathVariable String mailId,
//             @PathVariable String folder,
//             @PathVariable String email) {

//         Mail mail = mailRepo.findById(mailId).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         if (folder.equals("inbox") && email.equals(mail.getTo())) {
//             mail.setDeletedByReceiver(true);
//         } else if (folder.equals("sent") && email.equals(mail.getFrom())) {
//             mail.setDeletedBySender(true);
//         }

//         mailRepo.save(mail);
//         return ResponseEntity.ok("Moved to trash");
//     }

//     // ========================= RESTORE FROM TRASH =========================
//     @PutMapping("/restore/{mailId}/{email}")
//     public ResponseEntity<?> restoreMail(
//             @PathVariable String mailId,
//             @PathVariable String email) {

//         Mail mail = mailRepo.findById(mailId).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         if (email.equals(mail.getTo())) mail.setDeletedByReceiver(false);
//         if (email.equals(mail.getFrom())) mail.setDeletedBySender(false);

//         mailRepo.save(mail);
//         return ResponseEntity.ok("Mail restored");
//     }

//     // ========================= DELETE FOREVER =========================
//     @DeleteMapping("/trash-delete/{mailId}/{email}")
//     public ResponseEntity<?> deleteForever(
//             @PathVariable String mailId,
//             @PathVariable String email) {

//         Mail mail = mailRepo.findById(mailId).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         // If both sender and receiver deleted → delete permanently
//         boolean canDelete =
//                 (email.equals(mail.getTo()) && mail.isDeletedByReceiver()) ||
//                 (email.equals(mail.getFrom()) && mail.isDeletedBySender());

//         if (canDelete) {
//             mailRepo.delete(mail);
//             return ResponseEntity.ok("Mail permanently deleted");
//         }

//         return ResponseEntity.status(403).body("Not authorized to delete permanently.");
//     }

//     // ========================= DOWNLOAD ATTACHMENT =========================
//     @GetMapping("/attachment/{mailId}")
//     public ResponseEntity<?> downloadAttachment(@PathVariable String mailId) {
//         Mail mail = mailRepo.findById(mailId).orElse(null);
//         if (mail == null || mail.getAttachmentData() == null)
//             return ResponseEntity.notFound().build();

//         return ResponseEntity.ok()
//                 .contentType(MediaType.parseMediaType(mail.getAttachmentType()))
//                 .header(HttpHeaders.CONTENT_DISPOSITION,
//                         "attachment; filename=\"" + mail.getAttachmentName() + "\"")
//                 .header("X-Filename", mail.getAttachmentName())
//                 .body(new InputStreamResource(
//                         new ByteArrayInputStream(mail.getAttachmentData())
//                 ));
//     }
// }




// package com.example.randommail.controller;

// import com.example.randommail.model.Mail;
// import com.example.randommail.repository.MailRepository;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.core.io.InputStreamResource;
// import org.springframework.http.MediaType;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;
// import org.springframework.web.multipart.MultipartFile;

// import java.io.ByteArrayInputStream;
// import java.util.Date;
// import java.util.List;

// @RestController
// @RequestMapping("/api/mail")
// @CrossOrigin(origins = "http://localhost:3000")
// public class MailController {

//     @Autowired
//     private MailRepository mailRepository;

//     // ---------------- SEND MAIL ----------------
//     @PostMapping("/send")
//     public String sendMail(@RequestBody Mail mail) {
//         mail.setDate(new Date());
//         mailRepository.save(mail);
//         return "Mail Sent";
//     }

//     // ---------------- SEND MAIL WITH ATTACHMENT ----------------
//     @PostMapping(value = "/send-with-attachment", consumes = {"multipart/form-data"})
//     public String sendMailWithAttachment(
//             @RequestPart("mail") Mail mail,
//             @RequestPart(value = "file", required = false) MultipartFile file
//     ) {
//         try {
//             mail.setDate(new Date());
//             if (file != null && !file.isEmpty()) {
//                 mail.setAttachmentName(file.getOriginalFilename());
//                 mail.setAttachmentType(file.getContentType());
//                 mail.setAttachment(file.getBytes());
//             }
//             mailRepository.save(mail);
//             return "Mail Sent with Attachment";
//         } catch (Exception e) {
//             e.printStackTrace();
//             return "Error sending mail";
//         }
//     }

//     // ---------------- INBOX ----------------
//     @GetMapping("/inbox/{email}")
//     public List<Mail> getInbox(@PathVariable String email) {
//         List<Mail> inbox = mailRepository.findByToAndDeletedByReceiverFalseOrderByDateDesc(email);
//         inbox.removeIf(mail -> mail.getDate() == null);
//         return inbox;
//     }

//     // ---------------- SENT ----------------
//     @GetMapping("/sent/{email}")
//     public List<Mail> getSent(@PathVariable String email) {
//         List<Mail> sent = mailRepository.findByFromAndDeletedBySenderFalseOrderByDateDesc(email);
//         sent.removeIf(mail -> mail.getDate() == null);
//         return sent;
//     }

//     // ---------------- TRASH ----------------
//     @GetMapping("/trash/{email}")
//     public List<Mail> getTrash(@PathVariable String email) {
//         List<Mail> inboxTrash = mailRepository.findByToAndDeletedByReceiverTrueOrderByDateDesc(email);
//         List<Mail> sentTrash = mailRepository.findByFromAndDeletedBySenderTrueOrderByDateDesc(email);

//         inboxTrash.addAll(sentTrash);
//         inboxTrash.removeIf(mail -> mail.getDate() == null);
//         inboxTrash.sort((a, b) -> b.getDate().compareTo(a.getDate()));

//         return inboxTrash;
//     }

//     // ---------------- RESTORE MAIL ----------------
//     @PutMapping("/restore/{id}/{userEmail}")
//     public ResponseEntity<String> restoreMail(
//             @PathVariable String id,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if (mail.getTo().equals(userEmail) && mail.isDeletedByReceiver()) {
//                 mail.setDeletedByReceiver(false);
//             } else if (mail.getFrom().equals(userEmail) && mail.isDeletedBySender()) {
//                 mail.setDeletedBySender(false);
//             }
//             mailRepository.save(mail);
//             return ResponseEntity.ok("Mail restored successfully");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error restoring mail");
//         }
//     }

//     // ---------------- PERMANENT DELETE ----------------
//     @DeleteMapping("/trash-delete/{id}/{userEmail}")
//     public ResponseEntity<String> permanentDelete(
//             @PathVariable String id,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if ((mail.getTo().equals(userEmail) && mail.isDeletedByReceiver()) ||
//                 (mail.getFrom().equals(userEmail) && mail.isDeletedBySender())) {
//                 mailRepository.deleteById(id);
//             }
//             return ResponseEntity.ok("Mail permanently deleted");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error deleting mail");
//         }
//     }

//     // ---------------- DOWNLOAD ATTACHMENT ----------------
//     @GetMapping("/attachment/{id}")
//     public ResponseEntity<?> downloadAttachment(@PathVariable String id) {
//         try {
//             Mail mail = mailRepository.findById(id).orElse(null);
//             if (mail == null || mail.getAttachment() == null) {
//                 return ResponseEntity.notFound().build();
//             }

//             InputStreamResource resource =
//                     new InputStreamResource(new ByteArrayInputStream(mail.getAttachment()));

//             return ResponseEntity.ok()
//                     .header("X-Filename", mail.getAttachmentName())
//                     .contentType(MediaType.parseMediaType(mail.getAttachmentType()))
//                     .body(resource);

//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error downloading attachment");
//         }
//     }

//     // ---------------- MARK AS READ ----------------
//     @PutMapping("/mark-read/{id}")
//     public void markAsRead(@PathVariable String id) {
//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail != null) {
//             mail.setRead(true);
//             mailRepository.save(mail);
//         }
//     }

//     // ---------------- DELETE ----------------
//     @DeleteMapping("/delete/{id}/{folder}/{userEmail}")
//     public ResponseEntity<String> deleteMail(
//             @PathVariable String id,
//             @PathVariable String folder,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if ("inbox".equals(folder) && mail.getTo().equals(userEmail)) {
//                 mail.setDeletedByReceiver(true);
//             } else if ("sent".equals(folder) && mail.getFrom().equals(userEmail)) {
//                 mail.setDeletedBySender(true);
//             }
//             mailRepository.save(mail);
//             return ResponseEntity.ok("Mail deleted successfully");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error deleting mail");
//         }
//     }

//     // ---------------- CHECK USER EXISTS ----------------
//     @GetMapping("/check-user/{email}")
//     public ResponseEntity<?> checkUserExists(@PathVariable String email) {
//         boolean inboxExists = mailRepository.existsByTo(email);
//         boolean sentExists = mailRepository.existsByFrom(email);
//         boolean exists = inboxExists || sentExists;
//         return ResponseEntity.ok().body("{\"exists\":" + exists + "}");
//     }
// }


// package com.example.randommail.controller;

// import com.example.randommail.model.Mail;
// import com.example.randommail.repository.MailRepository;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.core.io.InputStreamResource;
// import org.springframework.http.MediaType;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;
// import org.springframework.web.multipart.MultipartFile;

// import java.io.ByteArrayInputStream;
// import java.util.Date;
// import java.util.List;

// @RestController
// @RequestMapping("/api/mail")
// @CrossOrigin(origins = "http://localhost:3000")
// public class MailController {

//     @Autowired
//     private MailRepository mailRepository;

//     // ---------------- SEND MAIL ----------------
//     @PostMapping("/send")
//     public String sendMail(@RequestBody Mail mail) {
//         mail.setDate(new Date());
//         mailRepository.save(mail);
//         return "Mail Sent";
//     }

//     // ---------------- SEND MAIL WITH ATTACHMENT ----------------
//     @PostMapping(value = "/send-with-attachment", consumes = {"multipart/form-data"})
//     public String sendMailWithAttachment(
//             @RequestPart("mail") Mail mail,
//             @RequestPart(value = "file", required = false) MultipartFile file
//     ) {
//         try {
//             mail.setDate(new Date());
//             if (file != null && !file.isEmpty()) {
//                 mail.setAttachmentName(file.getOriginalFilename());
//                 mail.setAttachmentType(file.getContentType());
//                 mail.setAttachment(file.getBytes());
//             }
//             mailRepository.save(mail);
//             return "Mail Sent with Attachment";
//         } catch (Exception e) {
//             e.printStackTrace();
//             return "Error sending mail";
//         }
//     }

//     // ---------------- INBOX ----------------
//     @GetMapping("/inbox/{email}")
//     public List<Mail> getInbox(@PathVariable String email) {
//         List<Mail> inbox = mailRepository.findByToAndDeletedByReceiverFalseOrderByDateDesc(email);
//         inbox.removeIf(mail -> mail.getDate() == null);
//         return inbox;
//     }

//     // ---------------- SENT ----------------
//     @GetMapping("/sent/{email}")
//     public List<Mail> getSent(@PathVariable String email) {
//         List<Mail> sent = mailRepository.findByFromAndDeletedBySenderFalseOrderByDateDesc(email);
//         sent.removeIf(mail -> mail.getDate() == null);
//         return sent;
//     }

//     // ---------------- TRASH ----------------
//     @GetMapping("/trash/{email}")
//     public List<Mail> getTrash(@PathVariable String email) {
//         List<Mail> inboxTrash = mailRepository.findByToAndDeletedByReceiverTrueOrderByDateDesc(email);
//         List<Mail> sentTrash = mailRepository.findByFromAndDeletedBySenderTrueOrderByDateDesc(email);

//         inboxTrash.addAll(sentTrash);
//         inboxTrash.removeIf(mail -> mail.getDate() == null);
//         inboxTrash.sort((a, b) -> b.getDate().compareTo(a.getDate()));

//         return inboxTrash;
//     }

//     // ---------------- RESTORE MAIL ----------------
//     @PutMapping("/restore/{id}/{userEmail}")
//     public ResponseEntity<String> restoreMail(
//             @PathVariable String id,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if (mail.getTo().equals(userEmail) && mail.isDeletedByReceiver()) {
//                 mail.setDeletedByReceiver(false);
//             } else if (mail.getFrom().equals(userEmail) && mail.isDeletedBySender()) {
//                 mail.setDeletedBySender(false);
//             }
//             mailRepository.save(mail);
//             return ResponseEntity.ok("Mail restored successfully");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error restoring mail");
//         }
//     }

//     // ---------------- PERMANENT DELETE ----------------
//     @DeleteMapping("/trash-delete/{id}/{userEmail}")
//     public ResponseEntity<String> permanentDelete(
//             @PathVariable String id,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if ((mail.getTo().equals(userEmail) && mail.isDeletedByReceiver()) ||
//                 (mail.getFrom().equals(userEmail) && mail.isDeletedBySender())) {
//                 mailRepository.deleteById(id);
//             }
//             return ResponseEntity.ok("Mail permanently deleted");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error deleting mail");
//         }
//     }

//     // ---------------- DOWNLOAD ATTACHMENT ----------------
//     @GetMapping("/attachment/{id}")
//     public ResponseEntity<?> downloadAttachment(@PathVariable String id) {
//         try {
//             Mail mail = mailRepository.findById(id).orElse(null);
//             if (mail == null || mail.getAttachment() == null) {
//                 return ResponseEntity.notFound().build();
//             }

//             InputStreamResource resource =
//                     new InputStreamResource(new ByteArrayInputStream(mail.getAttachment()));

//             return ResponseEntity.ok()
//                     .header("X-Filename", mail.getAttachmentName())
//                     .contentType(MediaType.parseMediaType(mail.getAttachmentType()))
//                     .body(resource);

//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error downloading attachment");
//         }
//     }

//     // ---------------- MARK AS READ ----------------
//     @PutMapping("/mark-read/{id}")
//     public void markAsRead(@PathVariable String id) {
//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail != null) {
//             mail.setRead(true);
//             mailRepository.save(mail);
//         }
//     }

//     // ---------------- DELETE ----------------
//     @DeleteMapping("/delete/{id}/{folder}/{userEmail}")
//     public ResponseEntity<String> deleteMail(
//             @PathVariable String id,
//             @PathVariable String folder,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if ("inbox".equals(folder) && mail.getTo().equals(userEmail)) {
//                 mail.setDeletedByReceiver(true);
//             } else if ("sent".equals(folder) && mail.getFrom().equals(userEmail)) {
//                 mail.setDeletedBySender(true);
//             }
//             mailRepository.save(mail);
//             return ResponseEntity.ok("Mail deleted successfully");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error deleting mail");
//         }
//     }

//     // ---------------- CHECK USER EXISTS ----------------
//     @GetMapping("/check-user/{email}")
//     public ResponseEntity<?> checkUserExists(@PathVariable String email) {
//         boolean inboxExists = mailRepository.existsByTo(email);
//         boolean sentExists = mailRepository.existsByFrom(email);
//         boolean exists = inboxExists || sentExists;
//         return ResponseEntity.ok().body("{\"exists\":" + exists + "}");
//     }

//     // ---------------- VOICE INBOX ----------------
//     @GetMapping("/voice/inbox/{email}")
//     public List<Mail> getVoiceInbox(@PathVariable String email) {
//         List<Mail> inbox = mailRepository.findByToAndDeletedByReceiverFalseAndVoiceTrueOrderByDateDesc(email);
//         inbox.removeIf(mail -> mail.getDate() == null);
//         return inbox;
//     }

//     // ---------------- VOICE SENT ----------------
//     @GetMapping("/voice/sent/{email}")
//     public List<Mail> getVoiceSent(@PathVariable String email) {
//         List<Mail> sent = mailRepository.findByFromAndDeletedBySenderFalseAndVoiceTrueOrderByDateDesc(email);
//         sent.removeIf(mail -> mail.getDate() == null);
//         return sent;
//     }

//     // ---------------- VOICE DELETE ----------------
//     @DeleteMapping("/voice/delete/{id}/{folder}/{userEmail}")
//     public ResponseEntity<String> deleteVoiceMail(
//             @PathVariable String id,
//             @PathVariable String folder,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if ("voice-inbox".equals(folder) && mail.getTo().equals(userEmail)) {
//                 mail.setDeletedByReceiver(true);
//             } else if ("voice-sent".equals(folder) && mail.getFrom().equals(userEmail)) {
//                 mail.setDeletedBySender(true);
//             }
//             mailRepository.save(mail);
//             return ResponseEntity.ok("Voice mail deleted successfully");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error deleting voice mail");
//         }
//     }

//     // ---------------- VOICE RESTORE ----------------
//     @PutMapping("/voice/restore/{id}/{userEmail}")
//     public ResponseEntity<String> restoreVoiceMail(@PathVariable String id, @PathVariable String userEmail) {
//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if (mail.getTo().equals(userEmail) && mail.isDeletedByReceiver()) {
//                 mail.setDeletedByReceiver(false);
//             } else if (mail.getFrom().equals(userEmail) && mail.isDeletedBySender()) {
//                 mail.setDeletedBySender(false);
//             }
//             mailRepository.save(mail);
//             return ResponseEntity.ok("Voice mail restored successfully");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error restoring voice mail");
//         }
//     }
// }



// package com.example.randommail.controller;

// import com.example.randommail.model.Mail;
// import com.example.randommail.repository.MailRepository;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.core.io.InputStreamResource;
// import org.springframework.http.MediaType;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;
// import org.springframework.web.multipart.MultipartFile;

// import java.io.ByteArrayInputStream;
// import java.util.Date;
// import java.util.List;

// @RestController
// @RequestMapping("/api/mail")
// @CrossOrigin(origins = "http://localhost:3000")
// public class MailController {

//     @Autowired
//     private MailRepository mailRepository;

//     // ---------------- SEND MAIL ----------------
//     @PostMapping("/send")
//     public String sendMail(@RequestBody Mail mail) {
//         mail.setDate(new Date());
//         mail.setVoice(false); // normal mails are not voice
//         mailRepository.save(mail);
//         return "Mail Sent";
//     }

//     // ---------------- SEND MAIL WITH ATTACHMENT ----------------
//     @PostMapping(value = "/send-with-attachment", consumes = {"multipart/form-data"})
//     public String sendMailWithAttachment(
//             @RequestPart("mail") Mail mail,
//             @RequestPart(value = "file", required = false) MultipartFile file
//     ) {
//         try {
//             mail.setDate(new Date());
//             mail.setVoice(false);
//             if (file != null && !file.isEmpty()) {
//                 mail.setAttachmentName(file.getOriginalFilename());
//                 mail.setAttachmentType(file.getContentType());
//                 mail.setAttachment(file.getBytes());
//             }
//             mailRepository.save(mail);
//             return "Mail Sent with Attachment";
//         } catch (Exception e) {
//             e.printStackTrace();
//             return "Error sending mail";
//         }
//     }

//     // ---------------- INBOX ----------------
//     @GetMapping("/inbox/{email}")
//     public List<Mail> getInbox(@PathVariable String email) {
//         List<Mail> inbox = mailRepository.findByToAndDeletedByReceiverFalseOrderByDateDesc(email);
//         inbox.removeIf(mail -> mail.getDate() == null);
//         return inbox;
//     }

//     // ---------------- SENT ----------------
//     @GetMapping("/sent/{email}")
//     public List<Mail> getSent(@PathVariable String email) {
//         List<Mail> sent = mailRepository.findByFromAndDeletedBySenderFalseOrderByDateDesc(email);
//         sent.removeIf(mail -> mail.getDate() == null);
//         return sent;
//     }

//     // ---------------- TRASH ----------------
//     @GetMapping("/trash/{email}")
//     public List<Mail> getTrash(@PathVariable String email) {
//         List<Mail> inboxTrash = mailRepository.findByToAndDeletedByReceiverTrueOrderByDateDesc(email);
//         List<Mail> sentTrash = mailRepository.findByFromAndDeletedBySenderTrueOrderByDateDesc(email);

//         inboxTrash.addAll(sentTrash);
//         inboxTrash.removeIf(mail -> mail.getDate() == null);
//         inboxTrash.sort((a, b) -> b.getDate().compareTo(a.getDate()));

//         return inboxTrash;
//     }

//     // ---------------- RESTORE MAIL ----------------
//     @PutMapping("/restore/{id}/{userEmail}")
//     public ResponseEntity<String> restoreMail(
//             @PathVariable String id,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if (mail.getTo().equals(userEmail) && mail.isDeletedByReceiver()) {
//                 mail.setDeletedByReceiver(false);
//             } else if (mail.getFrom().equals(userEmail) && mail.isDeletedBySender()) {
//                 mail.setDeletedBySender(false);
//             }
//             mailRepository.save(mail);
//             return ResponseEntity.ok("Mail restored successfully");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error restoring mail");
//         }
//     }

//     // ---------------- PERMANENT DELETE ----------------
//     @DeleteMapping("/trash-delete/{id}/{userEmail}")
//     public ResponseEntity<String> permanentDelete(
//             @PathVariable String id,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if ((mail.getTo().equals(userEmail) && mail.isDeletedByReceiver()) ||
//                 (mail.getFrom().equals(userEmail) && mail.isDeletedBySender())) {
//                 mailRepository.deleteById(id);
//             }
//             return ResponseEntity.ok("Mail permanently deleted");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error deleting mail");
//         }
//     }

//     // ---------------- DOWNLOAD ATTACHMENT ----------------
//     @GetMapping("/attachment/{id}")
//     public ResponseEntity<?> downloadAttachment(@PathVariable String id) {
//         try {
//             Mail mail = mailRepository.findById(id).orElse(null);
//             if (mail == null || mail.getAttachment() == null) {
//                 return ResponseEntity.notFound().build();
//             }

//             InputStreamResource resource =
//                     new InputStreamResource(new ByteArrayInputStream(mail.getAttachment()));

//             return ResponseEntity.ok()
//                     .header("X-Filename", mail.getAttachmentName())
//                     .contentType(MediaType.parseMediaType(mail.getAttachmentType()))
//                     .body(resource);

//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error downloading attachment");
//         }
//     }

//     // ---------------- MARK AS READ ----------------
//     @PutMapping("/mark-read/{id}")
//     public void markAsRead(@PathVariable String id) {
//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail != null) {
//             mail.setRead(true);
//             mailRepository.save(mail);
//         }
//     }

//     // ---------------- DELETE ----------------
//     @DeleteMapping("/delete/{id}/{folder}/{userEmail}")
//     public ResponseEntity<String> deleteMail(
//             @PathVariable String id,
//             @PathVariable String folder,
//             @PathVariable String userEmail) {

//         Mail mail = mailRepository.findById(id).orElse(null);
//         if (mail == null) return ResponseEntity.notFound().build();

//         try {
//             if ("inbox".equals(folder) && mail.getTo().equals(userEmail)) {
//                 mail.setDeletedByReceiver(true);
//             } else if ("sent".equals(folder) && mail.getFrom().equals(userEmail)) {
//                 mail.setDeletedBySender(true);
//             }
//             mailRepository.save(mail);
//             return ResponseEntity.ok("Mail deleted successfully");
//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Error deleting mail");
//         }
//     }

//     // ---------------- CHECK USER EXISTS ----------------
//     @GetMapping("/check-user/{email}")
//     public ResponseEntity<?> checkUserExists(@PathVariable String email) {
//         boolean inboxExists = mailRepository.existsByTo(email);
//         boolean sentExists = mailRepository.existsByFrom(email);
//         boolean exists = inboxExists || sentExists;
//         return ResponseEntity.ok().body("{\"exists\":" + exists + "}");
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
@RequestMapping("/api/mail")
@CrossOrigin(origins = "http://localhost:3000")
public class MailController {

    @Autowired
    private MailRepository mailRepository;

    // ---------------- SEND MAIL ----------------
    @PostMapping("/send")
    public String sendMail(@RequestBody Mail mail) {
        mail.setDate(new Date());
        mail.setVoice(false); // normal mails are not voice
        mailRepository.save(mail);
        return "Mail Sent";
    }

    // ---------------- SEND MAIL WITH ATTACHMENT ----------------
    @PostMapping(value = "/send-with-attachment", consumes = {"multipart/form-data"})
    public String sendMailWithAttachment(
            @RequestPart("mail") Mail mail,
            @RequestPart(value = "file", required = false) MultipartFile file
    ) {
        try {
            mail.setDate(new Date());
            mail.setVoice(false);
            if (file != null && !file.isEmpty()) {
                mail.setAttachmentName(file.getOriginalFilename());
                mail.setAttachmentType(file.getContentType());
                mail.setAttachment(file.getBytes());
            }
            mailRepository.save(mail);
            return "Mail Sent with Attachment";
        } catch (Exception e) {
            e.printStackTrace();
            return "Error sending mail";
        }
    }

    // ---------------- INBOX ----------------
    @GetMapping("/inbox/{email}")
    public List<Mail> getInbox(@PathVariable String email) {
        List<Mail> inbox = mailRepository.findByToAndDeletedByReceiverFalseOrderByDateDesc(email);
        inbox.removeIf(mail -> mail.getDate() == null || mail.isVoice());
        return inbox;
    }

    // ---------------- SENT ----------------
    @GetMapping("/sent/{email}")
    public List<Mail> getSent(@PathVariable String email) {
        List<Mail> sent = mailRepository.findByFromAndDeletedBySenderFalseOrderByDateDesc(email);
        sent.removeIf(mail -> mail.getDate() == null || mail.isVoice());
        return sent;
    }

    // ---------------- TRASH ----------------
    @GetMapping("/trash/{email}")
    public List<Mail> getTrash(@PathVariable String email) {
        List<Mail> inboxTrash = mailRepository.findByToAndDeletedByReceiverTrueOrderByDateDesc(email);
        List<Mail> sentTrash = mailRepository.findByFromAndDeletedBySenderTrueOrderByDateDesc(email);

        inboxTrash.addAll(sentTrash);
        inboxTrash.removeIf(mail -> mail.getDate() == null);
        inboxTrash.sort((a, b) -> b.getDate().compareTo(a.getDate()));

        return inboxTrash;
    }

    // ---------------- RESTORE MAIL ----------------
    @PutMapping("/restore/{id}/{userEmail}")
    public ResponseEntity<String> restoreMail(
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
            return ResponseEntity.ok("Mail restored successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error restoring mail");
        }
    }

    // ---------------- PERMANENT DELETE ----------------
    @DeleteMapping("/trash-delete/{id}/{userEmail}")
    public ResponseEntity<String> permanentDelete(
            @PathVariable String id,
            @PathVariable String userEmail) {

        Mail mail = mailRepository.findById(id).orElse(null);
        if (mail == null) return ResponseEntity.notFound().build();

        try {
            if ((mail.getTo().equals(userEmail) && mail.isDeletedByReceiver()) ||
                (mail.getFrom().equals(userEmail) && mail.isDeletedBySender())) {
                mailRepository.deleteById(id);
            }
            return ResponseEntity.ok("Mail permanently deleted");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error deleting mail");
        }
    }

    // ---------------- DOWNLOAD ATTACHMENT ----------------
    @GetMapping("/attachment/{id}")
    public ResponseEntity<?> downloadAttachment(@PathVariable String id) {
        try {
            Mail mail = mailRepository.findById(id).orElse(null);
            if (mail == null || mail.getAttachment() == null) {
                return ResponseEntity.notFound().build();
            }

            InputStreamResource resource =
                    new InputStreamResource(new ByteArrayInputStream(mail.getAttachment()));

            return ResponseEntity.ok()
                    .header("X-Filename", mail.getAttachmentName())
                    .contentType(MediaType.parseMediaType(mail.getAttachmentType()))
                    .body(resource);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error downloading attachment");
        }
    }

    // ---------------- MARK AS READ ----------------
    @PutMapping("/mark-read/{id}")
    public void markAsRead(@PathVariable String id) {
        Mail mail = mailRepository.findById(id).orElse(null);
        if (mail != null) {
            mail.setRead(true);
            mailRepository.save(mail);
        }
    }

    // ---------------- DELETE ----------------
    @DeleteMapping("/delete/{id}/{folder}/{userEmail}")
    public ResponseEntity<String> deleteMail(
            @PathVariable String id,
            @PathVariable String folder,
            @PathVariable String userEmail) {

        Mail mail = mailRepository.findById(id).orElse(null);
        if (mail == null) return ResponseEntity.notFound().build();

        try {
            if ("inbox".equals(folder) && mail.getTo().equals(userEmail)) {
                mail.setDeletedByReceiver(true);
            } else if ("sent".equals(folder) && mail.getFrom().equals(userEmail)) {
                mail.setDeletedBySender(true);
            }
            mailRepository.save(mail);
            return ResponseEntity.ok("Mail deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error deleting mail");
        }
    }

    // ---------------- CHECK USER EXISTS ----------------
    @GetMapping("/check-user/{email}")
    public ResponseEntity<?> checkUserExists(@PathVariable String email) {
        boolean inboxExists = mailRepository.existsByTo(email);
        boolean sentExists = mailRepository.existsByFrom(email);
        boolean exists = inboxExists || sentExists;
        return ResponseEntity.ok().body("{\"exists\":" + exists + "}");
    }
}
