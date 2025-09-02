package controller;

import jwt.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody Map<String, String> request) {
        String username = request.get("username");
        String userType = request.getOrDefault("userType", "user");
        
        // Simulated user data with different permission sets
        String role;
        List<String> permissions;
        
        switch (userType.toLowerCase()) {
            case "admin":
                role = "ADMIN";
                permissions = Arrays.asList("READ", "WRITE", "DELETE", "ADMIN");
                break;
            case "editor":
                role = "EDITOR";
                permissions = Arrays.asList("READ", "WRITE");
                break;
            case "viewer":
                role = "VIEWER";
                permissions = Arrays.asList("READ");
                break;
            case "writer":
                role = "WRITER";
                permissions = Arrays.asList("WRITE");
                break;
            default:
                role = "USER";
                permissions = List.of("READ");
        }
        
        String token = jwtUtil.generateToken(username, role, permissions);
        
        Map<String, Object> response = new HashMap<>();
        response.put("token", token);
        response.put("username", username);
        response.put("role", role);
        response.put("permissions", permissions);
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/user-types")
    public ResponseEntity<Map<String, Object>> getUserTypes() {
        Map<String, Object> userTypes = new HashMap<>();
        userTypes.put("admin", Arrays.asList("READ", "WRITE", "DELETE", "ADMIN"));
        userTypes.put("editor", Arrays.asList("READ", "WRITE"));
        userTypes.put("viewer", Arrays.asList("READ"));
        userTypes.put("writer", Arrays.asList("WRITE"));
        
        return ResponseEntity.ok(userTypes);
    }
}