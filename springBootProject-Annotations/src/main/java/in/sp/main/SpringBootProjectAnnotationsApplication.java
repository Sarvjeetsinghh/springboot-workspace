package in.sp.main;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringBootProjectAnnotationsApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootProjectAnnotationsApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		myclassbean().printMessage("neha");

	}

	public MyClass myclassbean() {
		return new MyClass();
	}

}

//@SpringBootApplication
//public class SpringBootProjectAnnotationsApplication {
//
//	public static void main(String[] args) {
//	 ApplicationContext context = SpringApplication.run(SpringBootProjectAnnotationsApplication.class, args);
//	 MyClass m = context.getBean(MyClass.class);
//	 m.printMessage("Anil");
//	}
//
//}
