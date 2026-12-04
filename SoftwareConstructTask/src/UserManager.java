import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Collections;
import java.io.IOException;

/**
 * Manages user accounts, access levels, and system logs.
 */
public class UserManager {

    //مريم محمد ابوعمره عبدالحليم , سكشن التلات فتره ٢
    private static final String STUDENT_ID = "811932245";

    /*
     Changed name from 'max_login_attempts' to UPPER_SNAKE_CASE ('MAX_LOGIN_ATTEMPTS')
     to follow Java naming conventions and Checkstyle rules
     */
    private static final int MAX_LOGIN_ATTEMPTS = 3;

    /*
         Problem:magic numbers in the logic
         Fix: named constants
     */

    private static final double GOLD_THRESHOLD = 5000;
    private static final double SILVER_THRESHOLD = 1000;
    private static final int HIGH_ACCESS_LEVEL = 500;

/*
Changed variable name from 'User_List' to camelCase ('userList')
to follow Java naming conventions and Checkstyle rules
 */
    private List<UserAccount> userList = new ArrayList<>();

    public static void main(String[] args) {
        UserManager manager = new UserManager();
        UserAccount user = new UserAccount
                ("testUser", "ADMIN", "u1", 6000.0, 500, "test@test.com");

        System.out.println("Running code...");
/*
 Problem: called non-existent 'process_UserData'
 Fix: 'processUserData'
 */
        manager.processUserData(user, "config.txt");
        System.out.println("Code finished running.");
    }
//    fixed name of function and parameter
    public void processUserData(UserAccount account, String configPath)
    {

        /*
         Problem: 'Temp_Var' was an unused variable with a bad name
         Fix: removed it
          int Temp_Var = 0;
         */

        /*
         Problem: if/else statements without braces are error-prone
         (Checkstyle NeedBraces)
         Fix: added braces.
         */

        if (account.getBalance() > GOLD_THRESHOLD)
        {
            account.setTier("GOLD");
        } else if (account.getBalance() > SILVER_THRESHOLD)
        {
            account.setTier("SILVER");
        }
        else
        {
            account.setTier("BRONZE");
        }

       /*
         Problem: Strings compared with '==' (compares references)instead of content
         Fix: Used null-safe equals() comparison
         */

        if ("ADMIN".equals(account.getRole()))
        {
            System.out.println("Admin logged in.");
        }

        // Problem: Integer compared with '==' or incompatible equals() call and may be null
        // Fix: Used null-safe Objects.equals() comparison
        if (Objects.equals(account.getAccessLevel(), HIGH_ACCESS_LEVEL )) {
            System.out.println("High level access granted.");
        }

        // Problem: email may be null (NullPointerException)
        // Fix: null check
        if (account.getEmail() != null && account.getEmail().contains("@")) {
            System.out.println("Valid email format.");
        }
        /* Problem: wrong variable name
                    reader never closed
                    generic Exception caught
          Fix: 'configPath', try-with-resources, specific exceptions.
         */
        try (BufferedReader br = new BufferedReader(new FileReader(configPath)))
        {
            String line = br.readLine();
            int count = Integer.parseInt(line);
            System.out.println("Log count: " + count);
        }
        catch (IOException e)
        {
            System.out.println("Error reading log file: " + e.getMessage());
        }
        catch (NumberFormatException e)
        {
            System.out.println("Log file does not contain a valid number.");
        }
        // Problem: wrong name 'User_List', Fix: 'userList'
        userList.add(account);
    }

    // Problem: returned internal mutable list (broken encapsulation)
    // Fix: Returned unmodifiable list view
    public List<UserAccount> getUsers()
    {
        return Collections.unmodifiableList(userList);
    }


    public UserAccount findUser(String username)
    {
        // Problem: wrong name 'User_List' Fix: 'userList'.
        for (UserAccount u : userList)
        {
            if (u.getUsername().equals(username))
            {
                return u;
            }
        }
        return null;
    }

    public String getStudentId()
    {
        return STUDENT_ID;
    }

    public static class UserAccount
    {
        private String username;
        private String role;

        private String userID;
        private double balance;
        private String tier;
        private Integer accessLevel;
        private String email;

        public UserAccount(String username, String role, String userID, double balance, Integer accessLevel, String email)
        {
            this.username = username;
            this.role = role;
            this.userID = userID;
            this.balance = balance;
            this.accessLevel = accessLevel;
            this.email = email;
        }

        public String getUsername() { return username; }
        public String getRole() { return role; }
        public String getUserID() { return userID; }
        public double getBalance() { return balance; }
        public String getTier() { return tier; }
        public void setTier(String tier) { this.tier = tier; }
        public Integer getAccessLevel() { return accessLevel; }
        public String getEmail() { return email; }

        @Override
        public boolean equals(Object o)
        {
            // Problem: ifs without braces. Fix: added braces.
            if (this == o)
            {
                return true;
            }
            if (!(o instanceof UserAccount))
            {
                return false;
            }
            UserAccount that = (UserAccount) o;
            return userID.equals(that.userID);
        }

        // Problem: equals() without hashCode() breaks the contract
        // Fix: added hashCode()
        @Override
        public int hashCode()
        {
            return userID.hashCode();
        }
    }
}