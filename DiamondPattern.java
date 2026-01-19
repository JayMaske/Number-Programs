class DiamondPattern{
	public static void main(String[] args) {
 int n = 8;
    for (int i=1;i<=n ;i++ ) {
         
         if(i<=n/2){
            for (int space =0;space<(n/2)-i ;space++ ) {
            System.out.print(" ");
         }
         for(int star=0;star<i;star++){
          System.out.print(" *");
          }
      }
          else if(i>n/2){
            for (int space = n/2;space<i ;space++) {
                System.out.print(" ");
            }
            for (int star = 0;star<n-i ;star++ ) {
                System.out.print(" *");
            }
          }
          System.out.println();
      }
          
     } 

	}
