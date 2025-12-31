package hospital;

public class patient {
	private String name;
	private int patientId;
	private String[] visits;
	
	private static int patientcount;
	
	static {
		patientcount=0;
	}
	public patient(String name,String[] visits) {
		this.patientId=++patientcount;
		this.name=name;
		this.visits=visits;
		
	}
	
	public void diplaydetails() {
		System.out.println("patient ID :" + patientId);
		System.out.println("Name: " + name);
		System.out.println("Visits: ");
		
		 for (String visit : visits) {
	            System.out.println(" - " + visit);
		 }
	     //System.out.println("------------------------");
	}

}
