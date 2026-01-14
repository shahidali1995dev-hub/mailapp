// // // package com.example.randommail.controller;

// // // import com.example.randommail.model.User;
// // // import com.example.randommail.repository.UserRepository;
// // // import org.springframework.beans.factory.annotation.Autowired;
// // // import org.springframework.http.ResponseEntity;
// // // import org.springframework.security.crypto.password.PasswordEncoder;
// // // import org.springframework.web.bind.annotation.*;

// // // @RestController
// // // @RequestMapping("/api/auth")
// // // public class AuthController {

// // //     @Autowired
// // //     private UserRepository userRepository;

// // //     @Autowired
// // //     private PasswordEncoder passwordEncoder;

// // //     @PostMapping("/register")
// // //     public ResponseEntity<String> registerUser(@RequestBody User user) {
// // //         try {
// // //             if(userRepository.existsByEmail(user.getEmail())){
// // //                 return ResponseEntity.badRequest().body("Email already exists");
// // //             }
// // //             user.setPassword(passwordEncoder.encode(user.getPassword()));
// // //             userRepository.save(user);
// // //             return ResponseEntity.ok("User registered successfully");
// // //         } catch (Exception e) {
// // //             return ResponseEntity.status(500).body("Error: " + e.getMessage());
// // //         }
// // //     }
// // // }


// // package com.example.randommail.controller;

// // import com.example.randommail.model.User;
// // import com.example.randommail.repository.UserRepository;
// // import org.springframework.beans.factory.annotation.Autowired;
// // import org.springframework.http.ResponseEntity;
// // import org.springframework.security.crypto.password.PasswordEncoder;
// // import org.springframework.web.bind.annotation.*;

// // @RestController
// // @RequestMapping("/api/auth")
// // public class AuthController {

// //     @Autowired
// //     private UserRepository userRepository;

// //     @Autowired
// //     private PasswordEncoder passwordEncoder;

// //     // Registration endpoint
// //     @PostMapping("/register")
// //     public ResponseEntity<String> registerUser(@RequestBody User user) {
// //         try {
// //             if (userRepository.existsByEmail(user.getEmail())) {
// //                 return ResponseEntity.badRequest().body("Email already exists");
// //             }
// //             user.setPassword(passwordEncoder.encode(user.getPassword()));
// //             userRepository.save(user);
// //             return ResponseEntity.ok("User registered successfully");
// //         } catch (Exception e) {
// //             return ResponseEntity.status(500).body("Error: " + e.getMessage());
// //         }
// //     }

// //     // Login endpoint
// //     @PostMapping("/login")
// //     public ResponseEntity<String> loginUser(@RequestBody User loginRequest) {
// //         try {
// //             User user = userRepository.findByEmail(loginRequest.getEmail());
// //             if (user == null) {
// //                 return ResponseEntity.badRequest().body("User not found");
// //             }

// //             // Compare raw password with encoded password
// //             if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
// //                 return ResponseEntity.badRequest().body("Invalid password");
// //             }

// //             return ResponseEntity.ok("Login successful");
// //         } catch (Exception e) {
// //             return ResponseEntity.status(500).body("Error: " + e.getMessage());
// //         }
// //     }
// // }


// package com.example.randommail.controller;

// import com.example.randommail.model.User;
// import com.example.randommail.repository.UserRepository;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
// import org.springframework.security.crypto.password.PasswordEncoder;
// import org.springframework.web.bind.annotation.*;

// import java.util.Map;

// @RestController
// @RequestMapping("/api/auth")
// public class AuthController {

//     @Autowired
//     private UserRepository userRepository;

//     @Autowired
//     private PasswordEncoder passwordEncoder;

//     // Register new user
//     @PostMapping("/register")
//     public ResponseEntity<Map<String, String>> registerUser(@RequestBody User user) {
//         try {
//             if(userRepository.existsByEmail(user.getEmail())) {
//                 return ResponseEntity.badRequest().body(Map.of("error", "Email already exists"));
//             }
//             user.setPassword(passwordEncoder.encode(user.getPassword()));
//             userRepository.save(user);
//             return ResponseEntity.ok(Map.of("message", "User registered successfully"));
//         } catch (Exception e) {
//             return ResponseEntity.status(500).body(Map.of("error", e.getMessage()));
//         }
//     }

//     // Login user
//     @PostMapping("/login")
//     public ResponseEntity<?> loginUser(@RequestBody User loginRequest) {
//         try {
//             User user = userRepository.findByEmail(loginRequest.getEmail());
//             if (user == null) {
//                 return ResponseEntity.status(401).body(Map.of("error", "Invalid email"));
//             }
//             if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
//                 return ResponseEntity.status(401).body(Map.of("error", "Invalid password"));
//             }
//             // Return user info as JSON
//             return ResponseEntity.ok(Map.of(
//                 "id", user.getId(),
//                 "name", user.getName(),
//                 "email", user.getEmail()
//             ));
//         } catch (Exception e) {
//             return ResponseEntity.status(500).body(Map.of("error", e.getMessage()));
//         }
//     }
// }



package com.example.randommail.controller;

import com.example.randommail.model.User;
import com.example.randommail.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody User user) {
        if(userRepository.existsByEmail(user.getEmail())){
            return ResponseEntity.badRequest().body("Email already exists");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        return ResponseEntity.ok("User registered successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody User user) {
        User existingUser = userRepository.findByEmail(user.getEmail());
        if(existingUser != null && passwordEncoder.matches(user.getPassword(), existingUser.getPassword())){
            // Return only necessary info
            return ResponseEntity.ok(new User(existingUser.getName(), existingUser.getEmail(), null));
        } else {
            return ResponseEntity.status(401).body("Invalid credentials");
        }
    }
}
