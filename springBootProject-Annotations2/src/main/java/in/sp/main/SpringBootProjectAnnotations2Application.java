package in.sp.main;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import in.sp.main.beans.Student;

@SpringBootApplication
public class SpringBootProjectAnnotations2Application implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootProjectAnnotations2Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		stdBean().displayStdDetails();
	}
	
	@Bean
	public Student stdBean() {
		return new Student("Nitesh", 101, 98.9f);
	}

}
