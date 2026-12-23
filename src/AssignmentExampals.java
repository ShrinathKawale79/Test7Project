public class AssignmentExampals {

    public static void main(String[] args) {

        //Logical Operators

        int a = 45;
        int b = 89;

        boolean x = true ;
        boolean y = false ;
        boolean z ;



        z= x && y ;
        System.out.println("x && y = " + z );

        z = x || y ;
        System.out.println("x || y = " + z);


        x = true;
        y = false;

        System.out.println("x = " + x);
        System.out.println("y = " + y);

        System.out.println("...y = !x...");

        y = !x ;
        x = !y ;

        System.out.println(" x = " + x);
        System.out.println(" y = " + y);

        System.out.println("------");

        a = 45;
        b = 56;
        System.out.println("a==b = " + (a==b));

        System.out.println("-------");

        a = 66;
        b = 25;
        System.out.println("a!=b = " + (a!=b));

        System.out.println("----------------");

        a = 98;
        b = 49 ;
        System.out.println(" a>=b = " + (a>=b));
        System.out.println("a<=b = " + (a<=b));
        System.out.println("a!=b = " + (a!=b));

        System.out.println("-----------");
        a = 55;
        b = 55;
        System.out.println("a==b = " + (a==b));
        System.out.println("a!=b = " + (a!=b));










    }
}
