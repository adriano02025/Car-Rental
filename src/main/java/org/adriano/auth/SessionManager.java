package org.adriano.auth;

import org.adriano.models.Clerk;

public class SessionManager
{
    private static Clerk currentClerk;
    
    public static void setCurrentClerk(Clerk clerk)
    {
        currentClerk = clerk;
    }
    
    public static Clerk getCurrentClerk()
    {
        return currentClerk;
    }
    
    public static boolean isLoggedIn()
    {
        return currentClerk != null;
    }
    
    public static void logout()
    {
        currentClerk = null;
    }
}
