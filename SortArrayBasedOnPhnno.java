package objects;


public class SortArrayBasedOnPhnno {
	public static void main(String[] args) {
		Student s1=new Student("Ajay",21,9553891082L);
		Student s2= new Student("Ram",21,9951501138L);
		Student s3=new Student("Gani",22,9959947740L);
		Student s4= new Student("Satish",23,6303136921L);
		Student arr[]= {s1,s2,s3,s4};
//		Arrays.sort(arr);
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length;j++) {
				if(arr[j].phnno>arr[i].phnno) {
					Student temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
		}
		
		
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i].name+" : "+arr[i].phnno);
		}
	}

}
