package objects;

class Student{
	String name;
	int age;
	Long phnno;
	Student(String name,int age,Long phnno){
		this.name=name;
		this.age=age;
		this.phnno=phnno;
		
	}
	
}

public class GroupStdentBasedOnAge {
	
	public static void main(String[] args) {
		Student s1=new Student("Ajay",21,9553891082L);
		Student s2= new Student("Ram",21,9951501138L);
		Student s3=new Student("Gani",22,9959947740L);
		Student s4= new Student("Satish",23,6303136921L);
		Student arr[]= {s1,s2,s3,s4};
		boolean vis[]=new boolean [arr.length];
		for(int i=0;i<arr.length;i++) {
//			int count=1;
			if(vis[i]) {
				continue;
			}
			vis[i]=true;
			System.out.print("age: "+arr[i].age+" Names -> "+arr[i].name);
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i].age==arr[j].age) 
					{
//					count++; 
					vis[j]=true;
					System.out.print(", "+arr[j].name);
					}
			}
//			System.out.println(arr[i].age+" : "+count);
			System.out.println();
			
			
			
		}
		
	}

}
