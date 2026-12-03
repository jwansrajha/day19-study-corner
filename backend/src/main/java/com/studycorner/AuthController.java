package com.studycorner;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.security.SecureRandom;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
@RestController
@RequestMapping("/api")
public class AuthController {
    record User(String name,String hash) {}
    record Registration(String name,String email,String password,String confirm) {}
    record Login(String email,String password) {}
    record Course(String title,List<String> notes) {}
    private final Map<String,User> users=new ConcurrentHashMap<>();
    private final BCryptPasswordEncoder encoder=new BCryptPasswordEncoder();
    private final Algorithm algorithm=Algorithm.HMAC256(new SecureRandom().generateSeed(32));
    private final Map<String,Course> courses=Map.of(
      "1",new Course("Computer Networks",List.of("HTTP is an application-layer protocol used to exchange requests and responses.","TCP provides reliable, ordered delivery of bytes.","DNS translates domain names into IP addresses.")),
      "2",new Course("Database",List.of("A primary key uniquely identifies a row.","A foreign key references a key in another or the same table.","SQL SELECT retrieves data from a database.")),
      "3",new Course("Java Programming",List.of("A class defines the structure and behavior of objects.","Encapsulation protects internal state through controlled access.","An interface defines a contract that classes can implement.")));
    private ResponseEntity<?> error(int status,String message){return ResponseEntity.status(status).body(Map.of("message",message));}
    private String email(String value){return value==null?"":value.trim().toLowerCase(Locale.ROOT);}
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Registration r){
        String email=email(r.email()); String p=r.password();
        if(r.name()==null||r.name().trim().length()<3||!email.matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+")||p==null||!p.matches("(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{8,}")||p.getBytes(java.nio.charset.StandardCharsets.UTF_8).length>72||!p.equals(r.confirm())) return error(400,"Check your name, email and password (maximum 72 UTF-8 bytes).");
        if(users.putIfAbsent(email,new User(r.name().trim(),encoder.encode(p)))!=null)return error(409,"This email is already registered.");
        return ResponseEntity.ok(Map.of("message","Account created."));
    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Login r){
        String email=email(r.email()); User user=users.get(email);
        if(user==null||r.password()==null||r.password().getBytes(java.nio.charset.StandardCharsets.UTF_8).length>72||!encoder.matches(r.password(),user.hash()))return error(401,"Incorrect email or password.");
        String token=JWT.create().withIssuer("study-corner").withSubject(email).withIssuedAt(Instant.now()).withExpiresAt(Instant.now().plusSeconds(3600)).sign(algorithm);
        return ResponseEntity.ok(Map.of("token",token));
    }
    @GetMapping("/course/{id}")
    public ResponseEntity<?> course(@PathVariable String id,@RequestHeader(value="Authorization",required=false) String auth){
        if(auth==null||!auth.startsWith("Bearer "))return error(401,"Login required.");
        try {String email=JWT.require(algorithm).withIssuer("study-corner").build().verify(auth.substring(7)).getSubject();if(email==null||!users.containsKey(email))return error(401,"Login required.");}catch(JWTVerificationException e){return error(401,"Invalid or expired token.");}
        Course c=courses.get(id);return c==null?error(404,"Subject not found."):ResponseEntity.ok(c);
    }
}
