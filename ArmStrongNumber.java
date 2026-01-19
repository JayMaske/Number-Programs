import java.util.Scanner;
class ArmStrongNumber{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number : ");
		int num =sc.nextInt();
        int temp = num;
        // count digit- power of each - add - compare
        while(temp!=0){
          int count=0;
          int last = temp%10;
          temp = temp/10;


        }
        public double factorial(){
        	
     double fact=1;
    for(int i =1;i<=num ;i++ ) {
        fact=fact*i;
    }
    System.out.print(fact);
        }
	}
}