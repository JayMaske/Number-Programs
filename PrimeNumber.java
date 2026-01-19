import java.util.Scanner;
class PrimeNumber{
	public static void main(String[] args) {
		System.out.print("Enter a Number : ");
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
        boolean isPrime=true;
		for (int i =2;i<num/2 ;i++ ) {
			if(num%i==0){isPrime=false;}
		}
		if(isPrime){
			System.out.println("Prime Number");
		}else{
			System.out.println("Not Prime Number");
		}
	}
}