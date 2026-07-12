package in.sp.main.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.sp.main.bean.Student;

@Configuration
public class AppConfig 
{
	@Bean
	public CommandLineRunner cmdlinerunner() {
		
		return new CommandLineRunner() {
			
			@Override
			public void run(String... args) throws Exception {
				showdetails().displayDetails();
				System.out.println("---------------------------------");
				showdetails2().displayDetails();
				
			}
		};
		
	}
	@Bean
	public Student showdetails()
	{
		return new Student("Alok", 213, 98.9f);
	}
	
	
	@Bean
	public Student showdetails2()
	{
		return new Student("Mohit", 214, 77.0f);
	}
}
