import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;

public class messagesSMS {

    //Account Sid and Token
    public static final String ACCOUNT_SID = System.getenv("ACCOUNT_SID");
    public static final String AUTH_TOKEN = System.getenv("AUTH_TOKEN");

    public static void main(String[] args) {
        Twilio.init(ACCOUNT_SID, AUTH_TOKEN);

        Message message = Message
                .creator(
                        new PhoneNumber(Credentials.getUserPhoneNumber()), //to number
                        new PhoneNumber(Credentials.getTwilioPhoneNumber()), //from number
                        "This message was send from Habib's Java Application"

                )
                .create();

        System.out.println(ACCOUNT_SID);
        System.out.println(message.getSid());
    }
}

