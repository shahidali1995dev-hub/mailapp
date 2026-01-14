// package com.example.randommail.repository;

// import com.example.randommail.model.Mail;
// import org.springframework.data.mongodb.repository.MongoRepository;
// import org.springframework.stereotype.Repository;

// import java.util.List;

// @Repository
// public interface MailRepository extends MongoRepository<Mail, String> {
//     List<Mail> findByToOrderByTimestampDesc(String to);
// }


// package com.example.randommail.repository;

// import com.example.randommail.model.Mail;
// import org.springframework.data.mongodb.repository.MongoRepository;
// import java.util.List;

// public interface MailRepository extends MongoRepository<Mail, String> {
//     List<Mail> findByTo(String to); // find all mails sent to this email
// }


// package com.example.randommail.repository;

// import com.example.randommail.model.Mail;
// import org.springframework.data.mongodb.repository.MongoRepository;
// import java.util.List;

// public interface MailRepository extends MongoRepository<Mail, String> {
//     // Find all mails received by this email
//     List<Mail> findByTo(String to);

//     // Find all mails sent by this email
//     List<Mail> findByFrom(String from);
// }

// package com.example.randommail.repository;

// import com.example.randommail.model.Mail;
// import org.springframework.data.mongodb.repository.MongoRepository;

// import java.util.List;

// public interface MailRepository extends MongoRepository<Mail, String> {

//     // Inbox: latest first
//     List<Mail> findByToOrderByTimestampDesc(String to);

//     // Sent mails: latest first
//     List<Mail> findByFromOrderByTimestampDesc(String from);
// }


// package com.example.randommail.repository;

// import com.example.randommail.model.Mail;
// import org.springframework.data.mongodb.repository.MongoRepository;
// import java.util.List;

// public interface MailRepository extends MongoRepository<Mail, String> {

//     List<Mail> findByToOrderByDateDesc(String to);

//     List<Mail> findByFromOrderByDateDesc(String from);
// }



// package com.example.randommail.repository;

// import com.example.randommail.model.Mail;
// import org.springframework.data.mongodb.repository.MongoRepository;
// import java.util.List;

// public interface MailRepository extends MongoRepository<Mail, String> {

//     // Fetch inbox mails that are NOT deleted by receiver
//     List<Mail> findByToAndDeletedByReceiverFalseOrderByDateDesc(String to);

//     // Fetch sent mails (all mails sent by this user)
//     List<Mail> findByFromOrderByDateDesc(String from);
// }


// package com.example.randommail.repository;

// import com.example.randommail.model.Mail;
// import org.springframework.data.mongodb.repository.MongoRepository;
// import java.util.Date;
// import java.util.List;

// public interface MailRepository extends MongoRepository<Mail, String> {

//     // Fetch inbox mails that are NOT deleted by receiver
//     List<Mail> findByToAndDeletedByReceiverFalseOrderByDateDesc(String to);

//     // Fetch sent mails (all mails sent by this user)
//     List<Mail> findByFromOrderByDateDesc(String from);

//     // ----------- NEW FEATURES BELOW (structure unchanged) ------------

//     // Trash - fetch deleted mails within 30 days
//     List<Mail> findByToAndDeletedByReceiverTrueAndDateAfterOrderByDateDesc(String to, Date after);

//     // Cleanup - fetch deleted mails older than 30 days
//     List<Mail> findByDeletedByReceiverTrueAndDateBefore(Date before);

//     // User exists check (sent OR inbox)
//     boolean existsByFrom(String from);
//     boolean existsByTo(String to);
// }


// package com.example.randommail.repository;

// import com.example.randommail.model.Mail;
// import org.springframework.data.mongodb.repository.MongoRepository;
// import java.util.List;

// public interface MailRepository extends MongoRepository<Mail, String> {

//     // Fetch inbox mails that are NOT deleted by receiver
//     List<Mail> findByToAndDeletedByReceiverFalseOrderByDateDesc(String to);

//     // Fetch inbox mails that are deleted by receiver (Trash)
//     List<Mail> findByToAndDeletedByReceiverTrueOrderByDateDesc(String to);

//     // Fetch sent mails (all mails sent by this user)
//     List<Mail> findByFromOrderByDateDesc(String from);
// }


// package com.example.randommail.repository;

// import com.example.randommail.model.Mail;
// import org.springframework.data.mongodb.repository.MongoRepository;
// import java.util.List;

// public interface MailRepository extends MongoRepository<Mail, String> {

//     // Fetch inbox mails that are NOT deleted by receiver
//     List<Mail> findByToAndDeletedByReceiverFalseOrderByDateDesc(String to);

//     // Fetch inbox mails that are deleted by receiver (Trash)
//     List<Mail> findByToAndDeletedByReceiverTrueOrderByDateDesc(String to);

//     // Fetch sent mails (all mails sent by this user)
//     List<Mail> findByFromOrderByDateDesc(String from);

//     // Fetch sent mails that are deleted by sender (Trash)
//     List<Mail> findByFromAndDeletedBySenderTrueOrderByDateDesc(String from);
// }



// package com.example.randommail.repository;

// import com.example.randommail.model.Mail;
// import org.springframework.data.mongodb.repository.MongoRepository;
// import java.util.List;

// public interface MailRepository extends MongoRepository<Mail, String> {

//     List<Mail> findByToAndDeletedByReceiverFalseOrderByDateDesc(String to); // inbox
//     List<Mail> findByFromOrderByDateDesc(String from); // sent
//     List<Mail> findByToAndDeletedByReceiverTrueOrderByDateDesc(String to); // inbox trash
//     List<Mail> findByFromAndDeletedBySenderTrueOrderByDateDesc(String from); // sent trash
// }


// package com.example.randommail.repository;

// import com.example.randommail.model.Mail;
// import org.springframework.data.mongodb.repository.MongoRepository;
// import java.util.List;

// public interface MailRepository extends MongoRepository<Mail, String> {

//     // Inbox
//     List<Mail> findByToAndDeletedByReceiverFalseOrderByDateDesc(String to);

//     // Sent
//     List<Mail> findByFromOrderByDateDesc(String from);

//     // Trash
//     List<Mail> findByToAndDeletedByReceiverTrueOrderByDateDesc(String to);
//     List<Mail> findByFromAndDeletedBySenderTrueOrderByDateDesc(String from);

//     // ---------------- Check user existence ----------------
//     boolean existsByTo(String email);
//     boolean existsByFrom(String email);
// }




// package com.example.randommail.repository;

// import com.example.randommail.model.Mail;
// import org.springframework.data.mongodb.repository.MongoRepository;

// import java.util.List;

// public interface MailRepository extends MongoRepository<Mail, String> {

//     // Inbox (exclude mails deleted by receiver)
//     List<Mail> findByToAndDeletedByReceiverFalseOrderByDateDesc(String to);

//     // Sent (exclude mails deleted by sender)
//     List<Mail> findByFromAndDeletedBySenderFalseOrderByDateDesc(String from);

//     // Trash
//     List<Mail> findByToAndDeletedByReceiverTrueOrderByDateDesc(String to);
//     List<Mail> findByFromAndDeletedBySenderTrueOrderByDateDesc(String from);

//     // ---------------- User existence check (any mail sent or received) ----------------
//     boolean existsByTo(String email);    // true if any mail sent to this email exists
//     boolean existsByFrom(String email);  // true if any mail sent from this email exists
// }



// package com.example.randommail.repository;

// import com.example.randommail.model.Mail;
// import org.springframework.data.mongodb.repository.MongoRepository;
// import java.util.List;

// public interface MailRepository extends MongoRepository<Mail, String> {

//     // Inbox (normal mails)
//     List<Mail> findByToAndDeletedByReceiverFalseAndVoiceFalseOrderByDateDesc(String to);

//     // Sent (normal mails)
//     List<Mail> findByFromAndDeletedBySenderFalseAndVoiceFalseOrderByDateDesc(String from);

//     // Trash (normal mails)
//     List<Mail> findByToAndDeletedByReceiverTrueAndVoiceFalseOrderByDateDesc(String to);
//     List<Mail> findByFromAndDeletedBySenderTrueAndVoiceFalseOrderByDateDesc(String from);

//     // Voice Inbox
//     List<Mail> findByToAndDeletedByReceiverFalseAndVoiceTrueOrderByDateDesc(String to);

//     // Voice Sent
//     List<Mail> findByFromAndDeletedBySenderFalseAndVoiceTrueOrderByDateDesc(String from);

//     // Voice Trash
//     List<Mail> findByToAndDeletedByReceiverTrueAndVoiceTrueOrderByDateDesc(String to);
//     List<Mail> findByFromAndDeletedBySenderTrueAndVoiceTrueOrderByDateDesc(String from);

//     // For checking user existence
//     boolean existsByTo(String to);
//     boolean existsByFrom(String from);
// }


package com.example.randommail.repository;

import com.example.randommail.model.Mail;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface MailRepository extends MongoRepository<Mail, String> {

    // Inbox
    List<Mail> findByToAndDeletedByReceiverFalseOrderByDateDesc(String to);

    // Sent
    List<Mail> findByFromAndDeletedBySenderFalseOrderByDateDesc(String from);

    // Trash
    List<Mail> findByToAndDeletedByReceiverTrueOrderByDateDesc(String to);
    List<Mail> findByFromAndDeletedBySenderTrueOrderByDateDesc(String from);

    // Voice Inbox
    List<Mail> findByToAndDeletedByReceiverFalseAndVoiceTrueOrderByDateDesc(String to);

    // Voice Sent
    List<Mail> findByFromAndDeletedBySenderFalseAndVoiceTrueOrderByDateDesc(String from);

    // Voice Trash
    List<Mail> findByToAndDeletedByReceiverTrueAndVoiceTrueOrderByDateDesc(String to);
    List<Mail> findByFromAndDeletedBySenderTrueAndVoiceTrueOrderByDateDesc(String from);

    // Check existence
    boolean existsByTo(String to);
    boolean existsByFrom(String from);
}
