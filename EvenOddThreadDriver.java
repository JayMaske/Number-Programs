class EvenOddThreadDriver{
	public static void main(String[] args) {
	   
	   EvenOddThread print = new EvenOddThread();
        
	   Thread oddThread = new Thread(()->{
	   	print.oddNum();
	   });
	   Thread evenThread = new Thread(()->{
        print.evenNum();
	   });

       oddThread.start();
       evenThread.start();


	}
}