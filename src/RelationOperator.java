public class RelationOperator {

    public static void main(String[] args) {

        //float & double exampals
        //Arthmatic operators.......01

        int a = 45;
        int b = 89;

        double c = 124.2358454554545454545;

        int d = (int) (a+c);
        double g = a+c ;
        float r = (float) (a+c);

        System.out.println("double c = " + c);
        System.out.println("d = " + d);
        System.out.println("g = " + g);
        System.out.println("r = " +r);

        System.out.println((int) (a+c));
        System.out.println(g);
        System.out.println(r);

      //Basic Exampals
        int x = 78;
        int y = 23;

        System.out.println("x = " + x);
        System.out.println("y = " + y);

        x = y ;
        System.out.println("x = " + x);
        System.out.println("y = " + y);

        System.out.println("=======================================================");
        //Assignment Operators..............02
        x = 100;
        y = 50;
        int z ;

        z = x + y ;
        System.out.println("z = " + z);
        System.out.println("x = " + x);

        x += y ;
        System.out.println("x +=y");
        System.out.println("x = " + x);

        x/=y ;
        System.out.println("x/=y");
        System.out.println("x = " + x);

        x%=y;
        System.out.println("x%=y");
        System.out.println("x = " + x);

        //Relation Operation Exampals................03
        //All Relation operator case Run in same path

        int u = 45;
        int v = 56 ;
        boolean w ;

        w = u < v ;
        System.out.println("w = " + w);

        w = u > v ;
        System.out.println(w);

        System.out.println(".................");
        w = u >= v ;
        System.out.println(w);

        w = u <= v ;
        System.out.println(w);

        w = u == v ;
        System.out.println(w);

        w = u != v ;
        System.out.println(w);

        System.out.println("------------");










    }
}
