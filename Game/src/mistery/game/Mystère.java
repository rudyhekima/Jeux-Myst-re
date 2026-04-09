package mistery.game;
import java.util.Scanner;
import java.util.Random;

public class Mystère {
	
  public static void equal(){
		System.out.println("============================");
	}

  public static void strom() {
	  System.out.println("***************************");
  }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner input= new Scanner (System.in);

      Random rand= new Random();
      int mystery=rand.nextInt(99) + 1;

      int meter =0;
      
      int maxtries=7;  
     
    while(meter < maxtries) {
	
	      equal();
          System.out.println("TROUVE LE NOMBRE MYSTERE ?");
          equal();
           int x=input.nextInt();
           meter++;
    
    
    if(x == mystery) {
    	System.out.println("BINGO ! TROUVER EN "+ meter +"_" + "ESSAIES"  );
    	break;
    }   else if(x < mystery) {
    	strom();
    	        System.out.println("ENCORE PLUS HAUT");
    	strom();
    }   else if(x > mystery) {
    	strom();
    	        System.out.println("ENCORE PLUS BAS");
    	strom();
    } 
    
    
    if(meter == maxtries) {
    	System.out.println("PERDUE ! LE NOMBRE ETAIT_" + mystery);
    }
    
   }
    input.close();
	    }

}
