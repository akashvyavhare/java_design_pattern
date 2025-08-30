package builder_design_pattern;

public class Student {

	private int id;
	private String name;
	private String email;
	private String address;
	private String education;
	private double marks;
	private boolean isIndian;

	Student(StudentBuilder studentBuilder) {
		this.id = studentBuilder.id;
		this.name = studentBuilder.name;
		this.email = studentBuilder.email;
		this.address = studentBuilder.address;
		this.education = studentBuilder.education;
		this.marks = studentBuilder.marks;
		this.isIndian = studentBuilder.isIndian;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}

	public String getAddress() {
		return address;
	}

	public String getEducation() {
		return education;
	}

	public double getMarks() {
		return marks;
	}

	public boolean isIndian() {
		return isIndian;
	}
	
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", email=" + email + ", address=" + address + ", education="
				+ education + ", marks=" + marks + ", isIndian=" + isIndian + "]";
	}


	static class StudentBuilder {

		private int id;
		private String name;
		private String email;
		private String address;
		private String education;
		private double marks;
		private boolean isIndian;
		
	
		public StudentBuilder setId(int id) {
			this.id = id;
			return this;
		}
		public StudentBuilder setName(String name) {
			this.name = name;
			return this;
		}
		public StudentBuilder setEmail(String email) {
			this.email = email;
			return this;
		}
		public StudentBuilder setAddress(String address) {
			this.address = address;
			return this;
		}
		public StudentBuilder setEducation(String education) {
			this.education = education;
			return this;
		}
		public StudentBuilder setMarks(double marks) {
			this.marks = marks;
			return this;
		}
		public StudentBuilder setIndian(boolean isIndian) {
			this.isIndian = isIndian;
			return this;
		}
		
		public Student build() {
			Student student = new Student(this);
			return student;
			 
		}

	}

}
