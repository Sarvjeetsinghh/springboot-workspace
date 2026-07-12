package in.sp.main;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import in.sp.main.bean.Student;

@SpringBootApplication
public class SpringBootBtrWayAnnotationApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootBtrWayAnnotationApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		stdBean().printStdDetails();
		System.out.println("--------------------------");
		stdBean2().printStdDetails();
		
	}
	
	@Bean
	public Student stdBean()
	{
		return new Student("Aditya", 210, 95.8f);
	}
	
	public Student stdBean2()
	{
		return new Student("NamanDhir", 211, 98.4f);
	}

}
