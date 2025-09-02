package controller;

import service.DocumentService;
import jwt.CustomUserDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/documents")
public class DocumentController {
    
    @Autowired
    private DocumentService documentService;
    
    @GetMapping("/read")
    public ResponseEntity<Map<String, Object>> readDocument() {
        try {
            String result = documentService.readDocument();
            return createResponse(true, result);
        } catch (AccessDeniedException e) {
            return createResponse(false, "❌ ACCESS DENIED: You don't have READ permission!");
        }
    }
    
    @PostMapping("/write")
    public ResponseEntity<Map<String, Object>> writeDocument() {
        try {
            String result = documentService.writeDocument();
            return createResponse(true, result);
        } catch (AccessDeniedException e) {
            return createResponse(false, "❌ ACCESS DENIED: You don't have WRITE permission!");
        }
    }
    
    @DeleteMapping("/delete")
    public ResponseEntity<Map<String, Object>> deleteDocument() {
        try {
            String result = documentService.deleteDocument();
            return createResponse(true, result);
        } catch (AccessDeniedException e) {
            return createResponse(false, "❌ ACCESS DENIED: You don't have DELETE permission!");
        }
    }
    
    @GetMapping("/admin")
    public ResponseEntity<Map<String, Object>> adminOperation() {
        try {
            String result = documentService.adminOperation();
            return createResponse(true, result);
        } catch (AccessDeniedException e) {
            return createResponse(false, "❌ ACCESS DENIED: You don't have ADMIN permission!");
        }
    }
    
    @GetMapping("/read-write")
    public ResponseEntity<Map<String, Object>> readWriteDocument() {
        try {
            String result = documentService.readWriteDocument();
            return createResponse(true, result);
        } catch (AccessDeniedException e) {
            return createResponse(false, "❌ ACCESS DENIED: You need both READ AND write permissions!");
        }
    }
    
    @GetMapping("/complex")
    public ResponseEntity<Map<String, Object>> complexPermissionCheck() {
        try {
            String result = documentService.complexPermissionCheck();
            return createResponse(true, result);
        } catch (AccessDeniedException e) {
            return createResponse(false, "❌ ACCESS DENIED: You need admin role OR both read+write permissions!");
        }
    }
    
    @GetMapping("/spel-check")
    public ResponseEntity<Map<String, Object>> spELPermissionCheck() {
        try {
            String result = documentService.spELPermissionCheck();
            return createResponse(true, result);
        } catch (AccessDeniedException e) {
            return createResponse(false, "❌ ACCESS DENIED: SpEL expression validation failed!");
        }
    }
    
    @GetMapping("/my-info")
    public ResponseEntity<Map<String, Object>> getMyInfo() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails userDetails = (CustomUserDetails) auth.getPrincipal();
        
        Map<String, Object> info = new HashMap<>();
        info.put("username", userDetails.getUsername());
        info.put("permissions", userDetails.getPermissions());
        info.put("authorities", auth.getAuthorities());
        
        return ResponseEntity.ok(info);
    }
    
    private ResponseEntity<Map<String, Object>> createResponse(boolean success, String message) {
        Map<String, Object> response = new HashMap<>();
        response.put("success", success);
        response.put("message", message);
        response.put("timestamp", System.currentTimeMillis());
        
        if (success) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.status(403).body(response);
        }
    }
}