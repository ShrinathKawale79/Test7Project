public class External {

    //oprators in java
    //1.Arthmatic oprator
    //2.Assignment oprator
    //3.Relation Oprator
    //4.Logical oprator

    //1.Assignment oprator  //+,-,*,/,%,++,--
    //2.Assignment oprator // =,+=,-=,*=,%=
    //3.Relation oprator // ==,>,<,>=,<=,!=

    public static void main(String[] args) {

        int a = 50;

        System.out.println("a = " +a);

       a +=50;
        System.out.println("a+=b = " + a);

        a -= 44;
        System.out.println("a-=44 = " + a);

         a*=55;
        System.out.println("a*=55 = " + a);

       a/=55;
        System.out.println("a/=55 = " + a);

       a%=48;
        System.out.println("a%=48 = " + a);


        System.out.println("====================================================");

        //3.Relation oprator // ==,>,<,>=,<=,!=


        int u = 45;
        int v = 56 ;
        boolean w ;

        w = u==v;
        System.out.println(w);

        w= u>=v;
        System.out.println("u>=v = " + w);

        w = u<=v;
        System.out.println(w);

        w=u>v;
        System.out.println(w);

        w=u<v;
        System.out.println(w);
        w = u!=v;
        System.out.println(w);

        System.out.println("================================================");

        //4.Logical oprator

        // &&,||,!
        //Annding ,Orring ,Not
        //Result in boolean

        int k = 45;
        int p = 56 ;
        boolean s;

        s = k>p || k<p;
        System.out.println(s);  //in orring both condition one condition is true result show

        s = k>p && k<p;
        System.out.println(s);//both condition is true result can be showed

       s = k>p ;
        System.out.println(!s);

        System.out.println("==========================================");


        boolean islogin=true;
        boolean isAdmin=false;

        System.out.println( !islogin  );

        System.out.println("===================oprators in java========================");












    }




}
