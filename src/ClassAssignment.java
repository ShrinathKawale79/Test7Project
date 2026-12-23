public class ClassAssignment {


    public static void main(String[] args) {
        for (int b = 1; b <= 10; b++)//.....1st Line Row
        {
            for (int a = 1; a <= b; a++)//......2nd is Line
            {
                System.out.print("*");
            }
            System.out.println();//Line Change
        }

        System.out.println();

        //Invarted Star Loop
        for (int b = 10; b >= 1; b--) //in Invarted Case 1st Line Opposite from 1st Line Vartical Star Loop
        {
            for (int a = 1; a <= b; a++) //Row
            {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println("=============================================");

        //Combine First & Third
        for (int b = 1; b <= 10; b++) //............1st
        {
            for (int a = 9; a >= b; a--)//.........2nd
            {
                System.out.print(" ");
            }

            for (int a = 1; a <= b; a++)//.........3rd
            {
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println();

        for (int b = 10; b >= 1; b--) //............1st
        {
            for (int a = 9; a >= b; a--)//.........2nd
            {
                System.out.print(" ");
            }

            for (int a = 1; a <= b; a++)//.........3rd
            {
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println("====================01=========================");

        for (int b = 1; b <= 10; b++) //............1st
        {
            for (int a = 9; a >= b; a--)//.........2nd
            {
                System.out.print(" ");
            }

            for (int a = 1; a <= b; a++)//.........3rd
            {
                System.out.print("* ");
            }
            System.out.println();
        }

        System.out.println("==================02===========================");

        for (int b = 10; b >= 1; b--) //............1st
        {
            for (int a = 9; a >= b; a--)//.........2nd
            {
                System.out.print(" ");
            }

            for (int a = 1; a <= b; a++)//.........3rd
            {
                System.out.print("* ");
            }
            System.out.println();
        }

        System.out.println("================03===========================");

        for (int b = 1; b <= 7; b++) {
            for (int a = 1; a <= b; a++) {
                System.out.print("*");
            }
            System.out.println();
        }

        //Invarted Star Loop
        for (int b = 6; b >= 1; b--) //Line
        {
            for (int a = 1; a <= b; a++) //Row
            {
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println("==============================");

        for (int b = 1; b <= 7; b++) //............1st
        {
            for (int a = 9; a >= b; a--)//.........2nd
            {
                System.out.print(" ");
            }

            for (int a = 1; a <= b; a++)//.........3rd
            {
                System.out.print("*");
            }
            System.out.println();
        }

        for (int b = 6; b >= 1; b--) //............1st
        {
            for (int a = 9; a >= b; a--)//.........2nd
            {
                System.out.print(" ");
            }

            for (int a = 1; a <= b; a++)//.........3rd
            {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println("==============04=====================");

        for (int b = 1; b <= 7; b++) //............1st
        {
            for (int a = 9; a >= b; a--)//.........2nd
            {
                System.out.print(" ");
            }

            for (int a = 1; a <= b; a++)//.........3rd
            {
                System.out.print("* ");
            }
            System.out.println();
        }

        for (int b = 6; b >= 1; b--) //............1st
        {
            for (int a = 9; a >= b; a--)//.........2nd
            {
                System.out.print(" ");
            }

            for (int a = 1; a <= b; a++)//.........3rd
            {
                System.out.print("* ");
            }
            System.out.println();
        }

        System.out.println("============05===================");

        for (int a = 1; a <= 10; a++)//Line 1 is Row..(10)
        {
            for (int b = 1; b <= 10 - a; b++)//......Line 2nd
            {
                System.out.print(" ");
            }
            for (int c = 1; c <= (2 * a - 1); c++) //.....Line 3rd
            {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println("==============================================");

        for (int a = 10; a >= 1; a--)//Line 1 is Row..(10)
        {
            for (int b = 1; b <= 10 - a; b++)//......Line 2nd
            {
                System.out.print(" ");
            }
            for (int c = 1; c <= (2 * a - 1); c++) //.....Line 3rd
            {
                System.out.print("*");
            }
            System.out.println();
        }


        System.out.println("==================================================");


    }
}