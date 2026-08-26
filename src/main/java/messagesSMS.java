import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;

public class messagesSMS {

    //Account Sid and Token
    public static final String ACCOUNT_SID = System.getenv("ACCOUNT_SID");
    public static final String AUTH_TOKEN = System.getenv("AUTH_TOKEN");

    //Main
    public static void main(String[] args) {
        Twilio.init(ACCOUNT_SID, AUTH_TOKEN);

        String recipient = args[0];
        String messageBody = args[1];

        Message message = Message
                .creator(
                        new PhoneNumber(recipient), //to number
                        new PhoneNumber(Credentials.getTwilioPhoneNumber()), //from number
                        messageBody

                )
                .create();

        //Log messages ID's
        System.out.println(message.getSid());
    }
}

