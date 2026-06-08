package praticesspringboot.praticesspringboot.impl;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import praticesspringboot.praticesspringboot.NotificationServices;

@Component
@Qualifier("smsNotif")
//@ConditionalOnProperty(name ="notification.type", havingValue = "sms")

public class SmsNotification  implements NotificationServices {
    @Override
    public void send(String message){
     System.out.println("send sms" +message);
    }
}