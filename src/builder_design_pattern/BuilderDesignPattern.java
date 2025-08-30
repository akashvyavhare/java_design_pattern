package builder_design_pattern;

public class BuilderDesignPattern {

	public static void main(String[] args) {
		
		System.out.println("******** Demo Of Builder Design Pattern ********** \n");
		
		 Student student = new Student.StudentBuilder().setId(101).setName("Akash").setEmail("akash@hmail.com").build();
		 
		 System.out.println("Student Createed using Builder Pattern \n "+ student);
		
	}
	
}
