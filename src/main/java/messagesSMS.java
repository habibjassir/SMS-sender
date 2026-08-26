import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;

public class messagesSMS {

    //Account Sid and Token
    public static final String ACCOUNT_SID = System.getenv("ACCOUNT_SID");
    public static final String AUTH_TOKEN = System.getenv("AUTH_TOKEN");
    public static final String TWILIO_PHONE_NUMBER = System.getenv("TWILIO_PHONE_NUMBER");


    //Main
    public static void main(String[] args) {

        if (args.length < 2) {
            System.out.println("Usage: mvn exec:java -Dexec.args=\"<recipient> <message>\""
            );
            return;
        }

        Twilio.init(ACCOUNT_SID, AUTH_TOKEN);

        String recipient = args[0]; //saved in java Main argument 1
        String messageBody = args[1]; //saved in java Main argument 2

        Message message = Message
                .creator(
                        new PhoneNumber(recipient), //to number
                        new PhoneNumber(TWILIO_PHONE_NUMBER), //from number
                        messageBody

                )
                .create();

        //Log messages ID's
        System.out.println("SMS sent successfully.");
        System.out.println("Message SID:" + message.getSid());

    }
}

