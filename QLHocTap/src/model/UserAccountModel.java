package model;

public class UserAccountModel {
    private String userId;
    private String displayName;
    private String role;
    private String status;

    public UserAccountModel() {
    }

    public UserAccountModel(String userId, String displayName, String role, String status) {
        this.userId = userId;
        this.displayName = displayName;
        this.role = role;
        this.status = status;
    }

    public String getUserId() { 
        return userId; 
    }
    
    public void setUserId(String userId) { 
        this.userId = userId; 
    }

    public String getDisplayName() { 
        return displayName; 
    }
    
    public void setDisplayName(String displayName) { 
        this.displayName = displayName; 
    }

    public String getRole() { 
        return role; 
    }
    
    public void setRole(String role) { 
        this.role = role; 
    }

    public String getStatus() { 
        return status; 
    }
    
    public void setStatus(String status) { 
        this.status = status; 
    }
}