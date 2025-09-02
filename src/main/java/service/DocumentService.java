package service;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

@Service
public class DocumentService {
    
    @PreAuthorize("hasAuthority('PERM_READ')")
    public String readDocument() {
        return "✅ READ ACCESS GRANTED: You can read this document content!";
    }
    
    @PreAuthorize("hasAuthority('PERM_WRITE')")
    public String writeDocument() {
        return "✅ WRITE ACCESS GRANTED: You can write/modify this document!";
    }
    
    @PreAuthorize("hasAuthority('PERM_DELETE')")
    public String deleteDocument() {
        return "✅ DELETE ACCESS GRANTED: You can delete this document!";
    }
    
    @PreAuthorize("hasAuthority('PERM_ADMIN')")
    public String adminOperation() {
        return "✅ ADMIN ACCESS GRANTED: You can perform administrative operations!";
    }
    
    // SpEL expressions for complex permissions
    @PreAuthorize("hasAuthority('PERM_READ') and hasAuthority('PERM_WRITE')")
    public String readWriteDocument() {
        return "✅ READ+WRITE ACCESS GRANTED: You can both read and write documents!";
    }
    
    @PreAuthorize("hasRole('ADMIN') or (hasAuthority('PERM_READ') and hasAuthority('PERM_WRITE'))")
    public String complexPermissionCheck() {
        return "✅ COMPLEX PERMISSION CHECK PASSED: You have admin role OR both read+write permissions!";
    }
    
    // Method that checks current user's permissions
    @PreAuthorize("authentication.principal.permissions.contains('READ')")
    public String spELPermissionCheck() {
        return "✅ SpEL PERMISSION CHECK PASSED: Custom SpEL expression validation successful!";
    }
}