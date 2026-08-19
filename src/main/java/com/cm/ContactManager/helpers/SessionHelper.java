package com.cm.ContactManager.helpers;

import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import jakarta.servlet.http.HttpSession;

@Component
public class SessionHelper {
    
    public void removeMessage() {
        try {
            // This grabs the current session and deletes the message attribute
            HttpSession session = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest().getSession();
            session.removeAttribute("msg"); 
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}