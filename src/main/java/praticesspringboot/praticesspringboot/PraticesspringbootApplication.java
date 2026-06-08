package praticesspringboot.praticesspringboot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;

import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class PraticesspringbootApplication implements CommandLineRunner {
   @Autowired
   paymentServices paymentServicesObj;

    @Autowired
    paymentServices paymentServicesObj2;


    //Injecting dependencies
    //Field way of injecting dependency not recommanded way of using dependencies
//    @Autowired
//    NotificationServices notificationServicesObj;

    //Use the qualifier in constructor
//    public PraticesspringbootApplication( @Qualifier("emailNotif") NotificationServices notificationservicesObj){
//        this.notificationServicesObj = notificationservicesObj;
//    }
    //constructor dependencies
//    final NotificationServices notificationServicesObj;
//
//    public PraticesspringbootApplication(NotificationServices notificationservicesObj){
//        this.notificationServicesObj = notificationservicesObj;
//    }
    @Autowired
    Map<String, NotificationServices> notificationServicesMap = new HashMap<>();

    public static void main(String[] args) {
		SpringApplication.run(PraticesspringbootApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        System.out.println(paymentServicesObj.hashCode());
        System.out.println(paymentServicesObj2.hashCode());

        paymentServicesObj.pay();
        paymentServicesObj2.pay();
        for (var NotificationServices : notificationServicesMap.entrySet()){
              System.out.println(NotificationServices.getValue());
            NotificationServices.getValue().send("hello");
        }

//        notificationServicesObj.send("hello");

    }
}
