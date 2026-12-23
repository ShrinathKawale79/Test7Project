package Interview;

public class Rashmi {
    public static void main(String[] args) {
        for (int a = 1; a <= 5; a++) //1,2,3,4,5
        {
            System.out.println(a);
            System.out.println("Hii");
        }
        System.out.println();

        for (int a = 5; a >= 1; a--) //5,4,3,2,1
        {
            System.out.println(a);
            System.out.println("Hii");
        }

        System.out.println("===================================");


        for (int i = 0; i < 5; i++)
        {
            for (int j = 0; j < 5; j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println("=================================");
//Triangle

        for (int x=1; x<=7; x++)
        {
         for (int y =9; y>=x; y--)
         {
             System.out.print(" ");
         }
         for (int z=1; z<=x; z++)
         {
             System.out.print("* ");
         }
            System.out.println();
    }
        for (int x=6; x>=1; x--)
        {
            for (int y =9; y>=x; y--)
            {
                System.out.print(" ");
            }
            for (int z=1; z<=x; z++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }

//star patter do prcatice Diamond,triangle

        for (int o=1; o<=5; o++)
        {
            for (int p=1; p<=o; p++)
            {
                System.out.print("*");
            }
            System.out.println();
        }

        //13.9.2026  prcticed
}}
