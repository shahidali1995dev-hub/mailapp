// package com.example.randommail.model;

// import org.springframework.data.annotation.Id;
// import org.springframework.data.mongodb.core.mapping.Document;

// import java.time.LocalDateTime;

// @Document(collection = "mails")
// public class Mail {

//     @Id
//     private String id;
//     private String from;
//     private String to;
//     private String subject;
//     private String body;
//     private LocalDateTime timestamp;

//     // Constructors
//     public Mail() {}
//     public Mail(String from, String to, String subject, String body, LocalDateTime timestamp) {
//         this.from = from;
//         this.to = to;
//         this.subject = subject;
//         this.body = body;
//         this.timestamp = timestamp;
//     }

//     // Getters and setters
//     public String getId() { return id; }
//     public String getFrom() { return from; }
//     public void setFrom(String from) { this.from = from; }
//     public String getTo() { return to; }
//     public void setTo(String to) { this.to = to; }
//     public String getSubject() { return subject; }
//     public void setSubject(String subject) { this.subject = subject; }
//     public String getBody() { return body; }
//     public void setBody(String body) { this.body = body; }
//     public LocalDateTime getTimestamp() { return timestamp; }
//     public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
// }


// package com.example.randommail.model;

// import org.springframework.data.annotation.Id;
// import org.springframework.data.mongodb.core.mapping.Document;

// @Document(collection = "mails")
// public class Mail {

//     @Id
//     private String id;

//     private String from;
//     private String to;
//     private String subject;
//     private String body;

//     // Getters and Setters
//     public String getId() { return id; }
//     public void setId(String id) { this.id = id; }

//     public String getFrom() { return from; }
//     public void setFrom(String from) { this.from = from; }

//     public String getTo() { return to; }
//     public void setTo(String to) { this.to = to; }

//     public String getSubject() { return subject; }
//     public void setSubject(String subject) { this.subject = subject; }

//     public String getBody() { return body; }
//     public void setBody(String body) { this.body = body; }
// }


// package com.example.randommail.model;

// import org.springframework.data.annotation.Id;
// import org.springframework.data.mongodb.core.mapping.Document;

// import java.time.LocalDateTime;

// @Document(collection = "mails")
// public class Mail {

//     @Id
//     private String id;

//     private String from;
//     private String to;
//     private String subject;
//     private String body;

//     private LocalDateTime timestamp = LocalDateTime.now(); // Auto date & time

//     private String attachmentName;  // file name: example.pdf
//     private String attachmentUrl;   // download URL

//     // -------------------------
//     // Getters & Setters
//     // -------------------------

//     public String getId() { return id; }
//     public void setId(String id) { this.id = id; }

//     public String getFrom() { return from; }
//     public void setFrom(String from) { this.from = from; }

//     public String getTo() { return to; }
//     public void setTo(String to) { this.to = to; }

//     public String getSubject() { return subject; }
//     public void setSubject(String subject) { this.subject = subject; }

//     public String getBody() { return body; }
//     public void setBody(String body) { this.body = body; }

//     public LocalDateTime getTimestamp() { return timestamp; }
//     public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

//     public String getAttachmentName() { return attachmentName; }
//     public void setAttachmentName(String attachmentName) { this.attachmentName = attachmentName; }

//     public String getAttachmentUrl() { return attachmentUrl; }
//     public void setAttachmentUrl(String attachmentUrl) { this.attachmentUrl = attachmentUrl; }
// }


// package com.example.randommail.model;

// import org.springframework.data.annotation.Id;
// import org.springframework.data.mongodb.core.mapping.Document;

// import java.util.Date;

// @Document(collection = "mails")
// public class Mail {

//     @Id
//     private String id;

//     private String from;
//     private String to;
//     private String subject;
//     private String body;

//     // NEW FIELDS
//     private Date date;

//     private String attachmentName;
//     private String attachmentType;
//     private byte[] attachment;

//     // ------------------ Getters & Setters ------------------

//     public String getId() {
//         return id;
//     }
//     public void setId(String id) {
//         this.id = id;
//     }

//     public String getFrom() {
//         return from;
//     }
//     public void setFrom(String from) {
//         this.from = from;
//     }

//     public String getTo() {
//         return to;
//     }
//     public void setTo(String to) {
//         this.to = to;
//     }

//     public String getSubject() {
//         return subject;
//     }
//     public void setSubject(String subject) {
//         this.subject = subject;
//     }

//     public String getBody() {
//         return body;
//     }
//     public void setBody(String body) {
//         this.body = body;
//     }

//     public Date getDate() {
//         return date;
//     }
//     public void setDate(Date date) {
//         this.date = date;
//     }

//     public String getAttachmentName() {
//         return attachmentName;
//     }
//     public void setAttachmentName(String attachmentName) {
//         this.attachmentName = attachmentName;
//     }

//     public String getAttachmentType() {
//         return attachmentType;
//     }
//     public void setAttachmentType(String attachmentType) {
//         this.attachmentType = attachmentType;
//     }

//     public byte[] getAttachment() {
//         return attachment;
//     }
//     public void setAttachment(byte[] attachment) {
//         this.attachment = attachment;
//     }
// }



// package com.example.randommail.model;

// import org.springframework.data.annotation.Id;
// import org.springframework.data.mongodb.core.mapping.Document;

// import java.util.Date;

// @Document(collection = "mails")
// public class Mail {

//     @Id
//     private String id;

//     private String from;
//     private String to;
//     private String subject;
//     private String body;

//     // NEW FIELDS
//     private Date date;

//     private String attachmentName;
//     private String attachmentType;
//     private byte[] attachment;

//     private boolean read; // NEW FIELD to track if mail has been read

//     // ------------------ Getters & Setters ------------------

//     public String getId() {
//         return id;
//     }
//     public void setId(String id) {
//         this.id = id;
//     }

//     public String getFrom() {
//         return from;
//     }
//     public void setFrom(String from) {
//         this.from = from;
//     }

//     public String getTo() {
//         return to;
//     }
//     public void setTo(String to) {
//         this.to = to;
//     }

//     public String getSubject() {
//         return subject;
//     }
//     public void setSubject(String subject) {
//         this.subject = subject;
//     }

//     public String getBody() {
//         return body;
//     }
//     public void setBody(String body) {
//         this.body = body;
//     }

//     public Date getDate() {
//         return date;
//     }
//     public void setDate(Date date) {
//         this.date = date;
//     }

//     public String getAttachmentName() {
//         return attachmentName;
//     }
//     public void setAttachmentName(String attachmentName) {
//         this.attachmentName = attachmentName;
//     }

//     public String getAttachmentType() {
//         return attachmentType;
//     }
//     public void setAttachmentType(String attachmentType) {
//         this.attachmentType = attachmentType;
//     }

//     public byte[] getAttachment() {
//         return attachment;
//     }
//     public void setAttachment(byte[] attachment) {
//         this.attachment = attachment;
//     }

//     public boolean isRead() {
//         return read;
//     }
//     public void setRead(boolean read) {
//         this.read = read;
//     }
// }


// package com.example.randommail.model;

// import org.springframework.data.annotation.Id;
// import org.springframework.data.mongodb.core.mapping.Document;

// import java.util.Date;

// @Document(collection = "mails")
// public class Mail {

//     @Id
//     private String id;

//     private String from;
//     private String to;
//     private String subject;
//     private String body;

//     private Date date;

//     private String attachmentName;
//     private String attachmentType;
//     private byte[] attachment;

//     private boolean read; // to track if mail has been read
//     private boolean deletedByReceiver = false; // NEW FIELD to track inbox deletion

//     // ------------------ Getters & Setters ------------------

//     public String getId() {
//         return id;
//     }
//     public void setId(String id) {
//         this.id = id;
//     }

//     public String getFrom() {
//         return from;
//     }
//     public void setFrom(String from) {
//         this.from = from;
//     }

//     public String getTo() {
//         return to;
//     }
//     public void setTo(String to) {
//         this.to = to;
//     }

//     public String getSubject() {
//         return subject;
//     }
//     public void setSubject(String subject) {
//         this.subject = subject;
//     }

//     public String getBody() {
//         return body;
//     }
//     public void setBody(String body) {
//         this.body = body;
//     }

//     public Date getDate() {
//         return date;
//     }
//     public void setDate(Date date) {
//         this.date = date;
//     }

//     public String getAttachmentName() {
//         return attachmentName;
//     }
//     public void setAttachmentName(String attachmentName) {
//         this.attachmentName = attachmentName;
//     }

//     public String getAttachmentType() {
//         return attachmentType;
//     }
//     public void setAttachmentType(String attachmentType) {
//         this.attachmentType = attachmentType;
//     }

//     public byte[] getAttachment() {
//         return attachment;
//     }
//     public void setAttachment(byte[] attachment) {
//         this.attachment = attachment;
//     }

//     public boolean isRead() {
//         return read;
//     }
//     public void setRead(boolean read) {
//         this.read = read;
//     }

//     public boolean isDeletedByReceiver() {
//         return deletedByReceiver;
//     }
//     public void setDeletedByReceiver(boolean deletedByReceiver) {
//         this.deletedByReceiver = deletedByReceiver;
//     }
// }


// package com.example.randommail.model;

// import org.springframework.data.annotation.Id;
// import org.springframework.data.mongodb.core.mapping.Document;

// import java.util.Date;

// @Document(collection = "mails")
// public class Mail {

//     @Id
//     private String id;

//     private String from;
//     private String to;
//     private String subject;
//     private String body;

//     private Date date;

//     private String attachmentName;
//     private String attachmentType;
//     private byte[] attachment;

//     private boolean read; // To track if mail has been read
//     private boolean deletedByReceiver = false; // Track if deleted from inbox (Trash)
//     private boolean deletedBySender = false;   // Track if deleted from sent folder

//     // ------------------ Getters & Setters ------------------

//     public String getId() {
//         return id;
//     }
//     public void setId(String id) {
//         this.id = id;
//     }

//     public String getFrom() {
//         return from;
//     }
//     public void setFrom(String from) {
//         this.from = from;
//     }

//     public String getTo() {
//         return to;
//     }
//     public void setTo(String to) {
//         this.to = to;
//     }

//     public String getSubject() {
//         return subject;
//     }
//     public void setSubject(String subject) {
//         this.subject = subject;
//     }

//     public String getBody() {
//         return body;
//     }
//     public void setBody(String body) {
//         this.body = body;
//     }

//     public Date getDate() {
//         return date;
//     }
//     public void setDate(Date date) {
//         this.date = date;
//     }

//     public String getAttachmentName() {
//         return attachmentName;
//     }
//     public void setAttachmentName(String attachmentName) {
//         this.attachmentName = attachmentName;
//     }

//     public String getAttachmentType() {
//         return attachmentType;
//     }
//     public void setAttachmentType(String attachmentType) {
//         this.attachmentType = attachmentType;
//     }

//     public byte[] getAttachment() {
//         return attachment;
//     }
//     public void setAttachment(byte[] attachment) {
//         this.attachment = attachment;
//     }

//     public boolean isRead() {
//         return read;
//     }
//     public void setRead(boolean read) {
//         this.read = read;
//     }

//     public boolean isDeletedByReceiver() {
//         return deletedByReceiver;
//     }
//     public void setDeletedByReceiver(boolean deletedByReceiver) {
//         this.deletedByReceiver = deletedByReceiver;
//     }

//     public boolean isDeletedBySender() {
//         return deletedBySender;
//     }
//     public void setDeletedBySender(boolean deletedBySender) {
//         this.deletedBySender = deletedBySender;
//     }
// }



package com.example.randommail.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Document(collection = "mails")
public class Mail {

    @Id
    private String id;

    private String from;
    private String to;
    private String subject;
    private String body;

    private Date date;

    private String attachmentName;
    private String attachmentType;
    private byte[] attachment;

    private boolean read; // To track if mail has been read
    private boolean deletedByReceiver = false; // Track if deleted from inbox (Trash)
    private boolean deletedBySender = false;   // Track if deleted from sent folder

    private boolean voice; // true if this is a voice mail

    // ------------------ Getters & Setters ------------------

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }

    public String getFrom() {
        return from;
    }
    public void setFrom(String from) {
        this.from = from;
    }

    public String getTo() {
        return to;
    }
    public void setTo(String to) {
        this.to = to;
    }

    public String getSubject() {
        return subject;
    }
    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getBody() {
        return body;
    }
    public void setBody(String body) {
        this.body = body;
    }

    public Date getDate() {
        return date;
    }
    public void setDate(Date date) {
        this.date = date;
    }

    public String getAttachmentName() {
        return attachmentName;
    }
    public void setAttachmentName(String attachmentName) {
        this.attachmentName = attachmentName;
    }

    public String getAttachmentType() {
        return attachmentType;
    }
    public void setAttachmentType(String attachmentType) {
        this.attachmentType = attachmentType;
    }

    public byte[] getAttachment() {
        return attachment;
    }
    public void setAttachment(byte[] attachment) {
        this.attachment = attachment;
    }

    public boolean isRead() {
        return read;
    }
    public void setRead(boolean read) {
        this.read = read;
    }

    public boolean isDeletedByReceiver() {
        return deletedByReceiver;
    }
    public void setDeletedByReceiver(boolean deletedByReceiver) {
        this.deletedByReceiver = deletedByReceiver;
    }

    public boolean isDeletedBySender() {
        return deletedBySender;
    }
    public void setDeletedBySender(boolean deletedBySender) {
        this.deletedBySender = deletedBySender;
    }

    public boolean isVoice() {
        return voice;
    }
    public void setVoice(boolean voice) {
        this.voice = voice;
    }
}

