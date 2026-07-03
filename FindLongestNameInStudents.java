package objects;
//import objects.Student;
//class Student{
//	String name;
//	int age;
//	Long phnno;
//	Student(String name,int age,Long phnno){
//		this.name=name;
//		this.age=age;
//		this.phnno=phnno;
//		
//	}
//}

public class FindLongestNameInStudents {
	public static void main(String[] args) {
		Student s1=new Student("Ajay",21,9553891082L);
		Student s2= new Student("Ram",21,9951501138L);
		Student s3=new Student("Gani",22,9959947740L);
		Student s4= new Student("Satish",23,6303136921L);
		Student arr[]= {s1,s2,s3,s4};
		int max=-1;
		Student ans=arr[0];
//		String str=null;
		for(int i=0;i<arr.length;i++) {
//			int count=1;
			if(arr[i].name.length()>max) {
				ans=arr[i];
				max=arr[i].name.length();
			}
		}
		System.out.println(ans.name+" "+ans.age+" "+ans.phnno);
	}

}
