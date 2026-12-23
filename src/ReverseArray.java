public class ReverseArray {

    public static void main(String[] args) {

        //Reverse In Array

        //Task -Reverse the given array

        int a[] = {10, 20, 23, 45, 89};  //Declaration & Initilization //index 0,1,2,3,4

        System.out.println("Printing array in right direction");

        for (int i = 0; i <= (a.length-1); i++) //For Loop case in Array ...a.length=Size
        {
            System.out.print(a[i] + ",");
        }
        System.out.println();
        //To show Array index in one line use this case

        System.out.println("=================01===================");//Array Right Diection


        //For Loop Reverse Case But Not Use in Array
        System.out.println("printing array in reverse direction");

        for (int i = (a.length - 1); i >= 0; i--) //This is not Array Reverse Logic but Statement correct
        {
            System.out.print(a[i] + ",");
        }
        System.out.println();
        //only statement correct ....(Answer show correct)

        System.out.println("===================02=====================");

        //Task -Reverse the given array    .............V.I.M.P..............

        int b[] = {10, 20, 23, 45, 89}; //  20Byte....//Array in Right Direction

        for (int i = 0; i < a.length; i++) {
            System.out.print(b[i] + ",");
        }
        System.out.println();

        System.out.println("==================03======================");

        //Logic Reverse The Array //89,45,23,20,10,
        //step 1-Declared New Array with same size......Step-01
        // int b[] = new [a.length]; // 20Byte

        //step-02 - copy array a in to b but in reverse order
        //By using Assignment oprator

        //b[0] =a[4]; // b[0]=89
        //b[1]=a[3];   //b[1]=45
        //b[2]=a[2]; //  b[2]=23
        //b[3]=a[1];  // b[3]=20
        //b[4]=a[0];  // b[4]=10

        //Step 3 - copy array b into array a as it is i.e.Index to Index

        //a[0] =b[0]; // a[0]=89
        //a[1]=b[1];  // a[1]=45
        //a[2]=b[2];  // a[1]=45
        //a[3]=b[3];  // a[1]=45
        //a[4]=b[4];  // a[1]=45

        //i.e. the logic is => b[i]=a[a.length-1) - i ] where i =>0,1,2,3,4
        //implement above logic into loop for optimization and better version

        //step-1..copy array a into array b but in reverse order

        int c [] = new int[a.length]; // 20 Byte......01
        //step-02...copy array a into array b but in reverse order
        //with logic => b[i]=a[(a.length-1)-1]  where i = 0,1,2,3,4

        for (int i = 0; i<=(a.length-1); i++) //.....02
        {
            b[i] = a[(a.length-1)-i];
        }

        //step 3-copy array b into array a as it is i.e.Index to Index
        //Can be achieved in one line

        a=b; //Index to index copy

        for (int i  = 0; i <=(a.length-1); i++) //.....03
        {
            System.out.print(a[i] + ",");
        }
        System.out.println();

        System.out.println("=================================================");

        //Reverse The Given ArrayA

        int x[] = {10,20,23,45,89};

        for (int i = 0; i<=(x.length-1); i++)
        {
            System.out.print(x[i] + ",");
        }
        System.out.println();

        //Reverse Case

        int d; //4 byte
        for (int i = 0; i<=((a.length-1)/2); i++)
        {
            d= a[i];
            a[i] = a[(a.length-1)-i];
            a[(a.length-1)-i]=d;
        }
        for (int i = 0; i<=(a.length-1); i++)
        {
            System.out.print(x[i] + ",");
        }
        System.out.println();




    }
}
