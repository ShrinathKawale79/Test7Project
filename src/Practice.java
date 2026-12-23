public class Practice {
    public static void main(String[] args) {


        //Assignment Operator...02

        int x = 78 ;
        int y = 23;

        x=y;
        System.out.println("x = " + x);
        System.out.println("y = " + y);

        System.out.println("------------------");

        int a = 100;
        float b = 50.0f;
        int z;

        z = (int) (a+b);
        System.out.println("z = " + z);

        System.out.println("-------------------");

        float j = 160.0f;
        int k = 40;
        float l ;

        l = j+=k;
        System.out.println(l);

        System.out.println("-------------");

        a = 155;
        b = 57.0f;
        int c ;

        c = a%=b;
        // Important Note:-
        //in divide,mod case automatically enter casting (int)
        //but in Add,subtract,multiply we have to use casting (int) as a condition mentioned
        //so we have to use as per case condition of casting (int)
        //1st oprand is float & second is interger int (complete no) so result is store in float/double (fractional) so not use casting (int)
        //if 1st oprand is integer & 2nd oprand is float/doublr & result store in integer so you can use a casting (int) oprand in +,-,* condition
        System.out.println("c = " + c);

        System.out.println("---------------" );

       float u = 65.0f;
       int v = 52;

       float w ;
       w = (u *=v);
        System.out.println("w = " + w);
        System.out.println("---------");

        System.out.println("---------------");

        // Logicsl oprators Exampals..................04
        boolean d = true;
        boolean e = false;
        boolean f;

        f= d&&e;
        System.out.println("f = " + f);

        f = d||e;
        System.out.println("f = " + f);

        f = !d ;
        System.out.println("f = " + f);

        f = !e;
        System.out.println("f = " + f);


        //Oprators in java completed..........
        //practice must be daily ...........................













    }
}
