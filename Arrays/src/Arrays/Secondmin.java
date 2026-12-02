package Arrays;

public class Secondmin {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     int[] array= {1,2,3,4,5,6};
     int lowest=Integer.MAX_VALUE;
     int second=Integer.MAX_VALUE;
     for(int value:array) {
    	 if(value<lowest) {
    		second=lowest;
    		lowest=value;
    		 
    	 }else if(value < second && value != lowest) {

    	        second = value;
     }
	}
System.out.println(second);
}}
