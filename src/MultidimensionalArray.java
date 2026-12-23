public class MultidimensionalArray {

    public static void main(String[] args) {

        //Multi Dimensional Array

        int a [] [] = {{10,20,30},{11,22,32},{45,52,78},{78,89,56}};

        System.out.println(a.length); //To find No of Row

        System.out.println(a[1].length); //Column show

        System.out.println(a[3][1
                ]);  //a[1]Row & a[2] Column...for column value show


        System.out.println("=====================================");

        //2D - @ Dimensional Array
        //Addition of Diagonal element
        //Compalsay This condition for that case  ......just Remind your mine like formulae

        int c [][] ={
                {10,20,30},
                {11,22,32},
                {45,52,78}
        };
         int sum = 0;

        for (int i = 0; i< c.length; i++)
        {
            sum = sum + c[i][i];  //...Formulae for this type case
        }
        System.out.println(sum);



        //sum = 0
        //sum = 0+10 =10; 1st repetion
        //sum = 10+22=32 ;2nd repetion
        //sum = 32+78=110; 3rd repetion


        System.out.println("====================================================");


        //Array in Assending order

        int x[] = {11,45,20,32,5};  //5,11,20,32,45

        for (int i = 0; i<x.length; i++)
        {
         for (int j = 4; j<x.length; j++)  {

             if (x[i]>x[j]) {
                 int temp = x[i];
                 x[i] = x[j];
                 x[j] = temp;
             }

             }
         }
        System.out.println("Assending Order");

   for (int i = 0; i<x.length; i++)
   {
       System.out.print(x[i]+",");
   }







    }

}
