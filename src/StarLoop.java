public class StarLoop {


    public static void main(String[] args) {

        //For Nested Loop
        //Exampal 1 // Result in Row use println statement
        for (int i = 1; i < 4; i++) // For Loop //1,2,3
        {
            System.out.println("Hello");
        }

        System.out.println();  // only line changes

        //Exampal 2 //Result in one line can use print statement
        for (int i = 0; i < 4; i++) {
            System.out.print("Hello");
        }
        System.out.println();

        //Exampal No 3 // For Loop
        for (int i = 0; i < 3; i++) {
            System.out.println("*******");
        }
        System.out.println("------==--1---------");//for line change


        //Nested For Loop
        // Exampal No 4 ..//Nested Loop Write Multipal Type of For Loop
        for (int i = 1; i <= 5; i++) //1,2,3,4,5
        {
            System.out.println("Hello");

            for (int a = 1; a <= 3; a++) //1,2,3
            {
                System.out.println("Testing");
            }

            System.out.println("Bye");

            System.out.println("------2------------");
            //Exampal No 5..
            //Println Result in Row
            {
                System.out.println("Hello");
                System.out.println("Hello");
                System.out.println("Hello");
            }
            //Print Statement Result in One Line

            {
                System.out.print("Hellooo");
                System.out.print("Hellooo");
                System.out.print("Hellooo");
            }

            System.out.println();// Space in Line
            System.out.println("--------------------------");

            //Exampal No 6..//Star Loop //by using nested Loop

            for (int b = 1; b <= 10; b++) // Row 1 To 10  //Break To 10th Row[Outer Line]
            {
                for (int a = 1; a <= b; a++)  //inner Line
                {
                    System.out.print("*");
                }
                System.out.println();//Compalsary method if not use after complete code Not Run Star Loop
            }


            System.out.println("===================");

            //Exampal No 7..
            for (int b = 10; b >= 1; b--) //Row
            {
                for (int a = 1; a <= b; a++)//Line
                {
                    System.out.print("*");
                }
                System.out.println();//Line Change..


            }
            System.out.println("------------------------------");

        }

        System.out.println("------------------------");

        for (int b = 1; b <= 10; b++) {
            for (int a = 1; a <= b; a++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        System.out.println("=================================");

        for (byte a = 1; a <= 11; a++) {
            for (byte b = 1; b <= a; b++) {
                System.out.print("*");
            }
            System.out.println();


            //Star Loop are Totally Logical Part & you can create own mind just do logic self its just a logical part


        }
    }}

