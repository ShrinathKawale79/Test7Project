public class Array {

    public static void main(String[] args) {

        //1.Declaration & Initilaztion ...Array in java

        int a[] = {10, 20, 23, 45, 89};      //Declartaion & initilation method //Index-0,1,2,3,4//Size=5

        int i = 0;
        System.out.println(a[i]); //a[0]=10  //index 1 st value show 0

        i = 1;
        System.out.println(a[i]);//a[1]=20 //Index 1 st value show 20

        i = 2;
        System.out.println(a[i]);//a[23]//index 2 nd value show 23

        System.out.println(" use loop counter 'j' as index also = varaible j will control the loop and array both ");

        for (int j = 0; j < 5; j++) //Loop case use index in same Line to show this case ......01
        {
            System.out.print(a[j] + " ,");
        }
        System.out.println();
        System.out.println("============================01=================================");


        //Case=1..To calculate array size in number using (a.length)
        System.out.println("calculate array size automatically using 'length' keyword");
        int size = a.length;
        System.out.println("size of array a = " + size);



        //Case=02.....Array index in one line (a.length)
        System.out.println("calculate array size automatically using 'length' keyword");
        int d = a.length; //............
        System.out.println("size of array a " + size); //Last index = (size - 1) i.e. (a.length-1)





        //Case=03...Array index in one Line(By using For Loop Regular)
        System.out.println("use 'size' variable in loop condition to calculate last index = for size need to use < ");
        for (int j = 0; j < 5; j++)
        {
            System.out.print(a[j] + ",");
        }
        System.out.println();




        //Case =04......Array index in one line (by using Size in for loop)
        System.out.println("use 'size' varaiable in loop condition to calculate last index = for size need to use <");
        for (int j = 0; j < size; j++) //.............02
        {
            System.out.print(a[j] + ",");
        }
        System.out.println();




        //Case =05....Array index in one line(Size-1 in for Loop)
        System.out.println("Use 'size' varaiable in loop condition = for (size-1) need to use <=");

        for (int j = 0; j <= (size - 1); j++) //..............03
        {
            System.out.print(a[j] + ",");
        }
        System.out.println();




       //Case=06.....
        System.out.println("Replace size with a.length = with <=use (a.length-1) i.e.last index");

        for (int j = 0; j < a.length; j++) //..........04
        {
            System.out.print(a[j] + ",");
        }
        System.out.println();




       // Case =07
        System.out.println("replace size with a.length = with<=use (a.length-1) i.e.last index");

        for (int j = 0; j <= (a.length - 1); j++)  //.........05
        {
            System.out.print(a[j] + ",");
        }





        //Imp Note:-
        //In Declaration & Initilaztion case :-
        //1.index single value show ...use eg.int i =0;, int=1; , int = 2; ....till index size
        //2.Index value in same line use Regular For Loop(For Loop Condn as per Array Size)..eg.array size 5 then for(int a=0; a<5; a++)
        //3.To index value use(a.length) eg.int size = a.length;
        //4.Index value in same line use Regular For Loop eg.for (int j = 0; j < 5; j++)
        //5.Index value in same Line use For Loop condition By using (size)eg.for (int j = 0; j < size; j++) &   for (int j = 0; j <= (size - 1); j++)
        //6.Index value in same Line use For Loop Condition By Using (a.length) eg.for (int j = 0; j < a.length; j++) & for (int j = 0; j <= (a.length - 1); j++)
        //This is above condition are use in Array Case in Declaration & Initlation case
        // int a [] = {10,20,30,40,50};  .........Declaration & initlation case
    }


}
