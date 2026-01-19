class EvenOddThread{
	private int num=1;
	private final int MAX = 10;
	private int eSum = 0;
	private int oSum = 0;
     
    public synchronized void oddNum(){
    	while(num<MAX){
    		if(num%2==0){
    			try{wait();}
    			catch(InterruptedException e){
    				e.printStackTrace();
    			}
    		}
    		System.out.println("Odd Number : "+num);
            oSum+=num;
            System.out.println("Odd sum "+oSum);
    		num++;
    		notify();
    	}
    }   
    public synchronized void evenNum(){
    	while(num<MAX){
    		if(num%2!=0){
    			try{
    				wait();	
    			}catch(InterruptedException e){
    				e.printStackTrace();	
    			}
    		}
    		System.out.println("Even Number : "+num);
            eSum+=num;
            System.out.println("Even Sum"+eSum);
             num++;
    		notify();
    	}
    }
    public int evenSum(){
       return eSum;
    }
    public int oddSum(){
    	return oSum;
    }
}