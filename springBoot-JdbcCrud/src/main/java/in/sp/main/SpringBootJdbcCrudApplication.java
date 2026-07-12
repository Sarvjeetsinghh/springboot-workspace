package in.sp.main;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import in.sp.main.dao.UserDao;
import in.sp.main.entity.User;

@SpringBootApplication
public class SpringBootJdbcCrudApplication implements CommandLineRunner {

	@Autowired
	private UserDao userdao;
	public static void main(String[] args) {
		SpringApplication.run(SpringBootJdbcCrudApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		
//		-----------------INSERTATION OPERATATION-----------------------
//		User user = new User("Aditya", "adiya@gmail.com", "male","Delhi");
//		
//		boolean status = userdao.insertUser(user);
//		if(status) 
//		{
//			System.out.println("User inserted successfully");
//		}
//		else
//		{
//			System.out.println("User Not inserted! Failed it");
//		}
		
//		 --------------------UPDATE OPERATATION 1------------------------------------
//		User user = new User("kamal", "kamal@gmail.com","female","Uttar Pradesh");
//		boolean status = userdao.updateUser(user);
//		
//		if(status)
//		{
//			System.out.println("User Update successful");
//		}
//		else
//		{
//			System.out.println("User Not update! Failed it");
//		}
		
//		 --------------------UPDATE OPERATATION 2------------------------------------
		User user = userdao.getUserByEmail("adiya@gmail.com");
		user.setCity("Gorakhpur");
		
		boolean status = userdao.updateUser(user);
		
		if(status)
		{
			System.out.println("User Update successful");
		}
		else
		{
			System.out.println("User Not update! Failed it");
		}
		
		
//		 ------------------DELETE OPERATATION------------------------
//		boolean status =userdao.deleteUserByEmail("kamal@gmail.com");
//		if(status)
//		{
//			System.out.println("delete user successfully");
//		}
//		else
//		{
//			System.out.println("delete user not successfully");
//		}
		
		
//		 -------------------SELECT ONE OPERATATION-------------------------
//		User user =userdao.getUserByEmail("adiya@gmail.com");
//		System.out.println("Name : " + user.getName());
//		System.out.println("Email Id. : " + user.getEmail());
//		System.out.println("Gender : " + user.getGender());
//		System.out.println("City : " + user.getCity());
		
//		 ----------------------SELECT ALL USERS OP--------------------------
//	    List<User> list = userdao.getAllUsers();
//		for(User user : list)
//		{
//			System.out.println("Name : " + user.getName());
//			System.out.println("Email Id. : " + user.getEmail());
//			System.out.println("Gender : " + user.getGender());
//			System.out.println("City : " + user.getCity());
//			
//			System.out.println("--------------------------------------------------");
//		}
		
		
	}
}
