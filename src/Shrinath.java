public class Shrinath {


    public static void main(String[] args) {

        //Array in java
        //1.Declaration & initilaztion

        int a[] = {10,20,30,40,50};

        int b = 0;
        System.out.println(a[b]);

        b = 4;
        System.out.println(a[b]);

        for (int x = 0; x < 5; x++)
        {System.out.print(a[x] +",");}
        System.out.println();


        int size = a.length;
        System.out.println("Size of array = " + size);

        for (int y=0; y<size; y++)
        { System.out.print(a[y] +",");}
        System.out.println();

        for (int y=0; y<(size-1); y++)
        { System.out.print(a[y] +",");}
        System.out.println();

        for (int z = 0; z<a.length; z++)
        {
            System.out.print(a[z] +",");
        }
        System.out.println();

        for (int z = 0; z<(a.length-1); z++)
        {
            System.out.print(a[z] +",");
        }
        System.out.println();

        int k = a.length;
        {
            System.out.println("size array = " + k);
        }

//a.length......size
        //<Size  , <=size
        //<a.length,,<=(a.length-1)






    }


}
