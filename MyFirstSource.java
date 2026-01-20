import java.util.Scanner; 

public class MyFirstSource {
    public static void main(String [] args){
        Scanner input = new Scanner(System.in) ; 
            String name = ""; 
                double price  ;
                double total = 0  ; 
                double taxAmount = 0.15 ;
                double final_price  ;
                double taxValue ;  
                    int quantity  ; 
        System.out.println("Product Name  = ") ; 
                name = input.next() ; 

        System.out.print("price Product $ =" ) ;
                price = input.nextDouble() ;    
        System.out.print("Quantity = " ) ; 
                quantity = input.nextInt() ;
        System.out.println("--------------") ;  

                total =  price * quantity  ; 

        System.out.printf("Total = %.2f" , total ) ; 

                taxValue = total * taxAmount ; 

        System.out.printf("\nTax (15%%) =  %.2f" ,  taxValue );

                final_price = total + (total * taxAmount) ; 
                
        System.out.printf("\nFinal price = %.2f" , final_price);
    }   
}
