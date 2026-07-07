package in.sp.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBootProjectWebByInitializrApplication {

	public static void main(String[] args) {
		System.out.println("spring boot app started");
		SpringApplication.run(SpringBootProjectWebByInitializrApplication.class, args);
		System.out.println("spring boot app finished..");
	}

}
