package praticesspringboot.praticesspringboot;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class paymentServices {
    public void pay(){
        System.out.println("payment");
    }

    @PostConstruct
    public void beforInitilized(){
        System.out.println("Before Initilized");
    }

    @PreDestroy
    public void afterDistroy(){
        System.out.println("after distory");
    }
}
