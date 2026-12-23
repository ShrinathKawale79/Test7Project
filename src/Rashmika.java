public class Rashmika {

    public static void main(String[] args) {


        //Reverse The Given Array

        int x[] = {10,20,23,45,89};

        for (int i = 0; i<=(x.length-1); i++)
        {
            System.out.print(x[i] + ",");
        }
        System.out.println();

        //Reverse Case

        int d; //4 byte
        for (int i = 0; i<=((x.length-1)/2); i++)
        {
            d= x[i];
            x[i] = x[(x.length-1)-i];
            x[(x.length-1)-i]=d;
        }
        for (int i = 0; i<=(x.length-1); i++)
        {
            System.out.print(x[i] + ",");
        }
        System.out.println();

        System.out.println("========================================================");


        //Array in Java
        //1.Declaration & Initilazation

        int a [] = { 10,20,33,44,55}; //.........Array Declaration & Initilization Case

        for (int b = 0; b< a.length; b++)
        {
            System.out.print(a[b]+",");
        }
        System.out.println();



        for (int b = 0; b<=(a.length-1); b++) //a.length = 5
        {
            System.out.print(a[b]+",");
        }
        System.out.println();


        int size = a.length;
        System.out.println("size = " + size);

        for (int e=0; e<size; e++)
        {
            System.out.print(a[e]+",");
        }
        System.out.println();

       for (int z=0; z<5; z++)
       {
           System.out.print(a[z]+",");
       }
        System.out.println();

      for (int s = 0; s<=(5-1); s++)
      {
          System.out.print(a[s]+",");
      }
        System.out.println();

      //All Above methods are used in Array Declaration & Initilaztion Case For Declaration From Right in One Line


        System.out.println("=====================================================");


        int u [] = {11,22,33,44,55};

                for (d=0; d<=(u.length-1); d++)
                {
                    System.out.print(u[d]+",");
                }
        System.out.println();

                // For Reverse Array use this method

        int j; //4 byte  ..01
        for (int i = 0; i<=((u.length-1)/2); i++)  //..02
        {
            j= u[i];
            u[i] = u[(u.length-1)-i];
            x[(x.length-1)-i]=j;      //Compalsary Formulae
        }
        for (int i = 0; i<=(u.length-1); i++)
        {
            System.out.print(u[i] + ",");
        }
        System.out.println();


        System.out.println("=========================================");


        int p [] = {101,201,301,401,501};

        for (int q=0; q<=(p.length-1); q++)
        {
            System.out.print(p[q]+",");
        }
        System.out.println();


        //Reverse Array


        int m;
        for (int l=0; l<=((p.length-1)/2); l++)
        {
            m=p[l];      //Formulae Compalsary But Use Own logic on that & Not Read Formulae Create to own logic
            p[l] = p [(p.length-1)-l];
            p[(p.length-1)-l]=m;

        }
        for (int l=0; l<=(p.length-1);l++)
        {
            System.out.print(p[l]+",");
        }
        System.out.println();


        //1.Variable in java
        //2.oprator in java
        //3.conditional statement
        //4.Loops in java
        //5.Methods in java
        //6.Array in java
        //Above all syallabus Revised........... on daily basis & Practice what Teach Today
        //And Practice Teach up To completed Syallabus on Daily Basis
        //Assignment completed on daily basis
        //******Be Work Smart*****************
        //I Can,I DO, I Do It Easily Be work Hard & Smart...............786








    }
}
