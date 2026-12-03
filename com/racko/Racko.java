import java.util.Scanner;

import java.io.IOException;

public class Racko {


    static void RackoDoes( int x ){

        System.out.println(x);

    }

    static void RackoDoes( double y  ){

        System.out.println(y);

        return;

    }

    static void RackoDoes( String z  ){
        
        System.out.println(z);

    }

    

    public static void main( String [] args) 

    throws IOException {

        System.out.println(" Enter your name :");

        Scanner object = new Scanner(System.in);

        String value;

        value = object.next();


        System.out.println(" Enter your age :");

        Scanner object2 = new Scanner (System.in);

        Float value2;

        value2 = object2.nextFloat();

        int a = 10 ;

        RackoDoes(a);

        RackoDoes(6);

        RackoDoes(2.88);

        RackoDoes("reead");

        RackoDoes(value);

        RackoDoes(value2);

        object.close();
        object2.close();
    }
}
