
public class Credentials {

    private static String twilioPhoneNumber = "+17753839059";
    private static String userPhoneNumber = "+16722000927";


    public static String  getTwilioPhoneNumber() {
        return twilioPhoneNumber;
    }

    public static String getUserPhoneNumber() {
        return userPhoneNumber;
    }
    
    public void setTwilioPhoneNumber(String twilioPhoneNumber) {
        this.twilioPhoneNumber = twilioPhoneNumber;
    }

    public void setUserPhoneNumber(String userPhoneNumber) {
        this.userPhoneNumber = userPhoneNumber;
    }
}
