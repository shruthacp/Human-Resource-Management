package net.javaguides.hrms.util;

public class EmailTest {
    public static void main(String[] args) {
        try {
            net.javaguides.hrms.util.EmailUtil.sendEmail(
                "shrutha2100@gmail.com", // Receiver
                "Test Email from HRMS",  // Subject
                "This is a test email to check configuration."  // Body
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
