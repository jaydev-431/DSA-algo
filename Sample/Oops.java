package Sample;

public class Oops {
	
	static  class Student{
	   public	int id ;
	    private String name ;
		private float marks ;
		
		public  void setId(int id ) {
			this.id = id ;
		}
		
	}
	
//	int , flaot , char , bool - primitive
	
	
	public static void main(String[] args) {
		Oops o = new Oops();
	Student s = new Student();
		s.setId(10);
		System.out.println(s.id);

	}
	
}
