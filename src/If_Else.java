import javax.swing.*;

public class If_Else {

    public static void main(String[] args) {

        //if Exampals..01

        System.out.println("start the program");

        int time = 14;
        if (time > 13) {
            System.out.println("GOOD AFTERNOON");

            System.out.println("---------------");

        }

        int pin = 123;
        if (pin == 123) {

            System.out.println("Balance Check");
            System.out.println("Money Withdraw");
            System.out.println("Pin change");
            System.out.println("End of program");
        }
        System.out.println("---------------------");

        int number = 11;
        if (number > 10) {
            System.out.println("Big number");
        }


        int money = 55;
        if (money == 55) {

            System.out.println("correct value");
        }

        System.out.println("----------------------------------");
        //if & else Exampals....02

        int p = 12;
        int q = 45;
        int r = 23;

        if (p <= q || p >= r) {
            System.out.println("Largest number is p = " + p);
        }

        if (q >= p && q >= r) {

            System.out.println("Largest number is q = " + q);
        }

        if (r <= p || r <= q) {
            System.out.println("Largest Number is r = " + r);
        }
        System.out.println("---------------------------------");

        //2...if else combine Exampals....

        int date = 14;//...Condition

        if (date <= 12)  //...........Statement
        {
            System.out.println("Good afternoon");    //if true show output
        } else                                         //if false show output
        {
            System.out.println("Good Morning");
        }

        System.out.println("----------------------------");

        int x = 12;
        int y = 45;

        if (x >= y) {
            System.out.println("Largest Number is x = " + x);
        } else {
            System.out.println("Smallar  Number y = " + y);
        }
        System.out.println("----------------------------------------");

        int u = 45;
        int v = 48;
        int w = 86;

        if (u >= w || u >= v) {
            System.out.println("Greater Value");
        } else {
            System.out.println("smaller value");
        }
        if (v > u || v >= w) {
            System.out.println("Big value");
        } else {
            System.out.println("small value");
        }
        System.out.println("--------------------------");

        int value = 100;

        if (value == 50) {
            System.out.println("Equal Value");
        } else {
            System.out.println("Not Equal Value");
        }
        if (value == 100) {
            System.out.println("same value");
        } else {
            System.out.println("Not Same Value");
        }

        System.out.println("finished.................");

        //Nested if...............03
        //In Nested if condition is multiple but 1st condition false next condition is false automatically
        //Condition depends upon every one if 1st condition is false skip further condion in Nestef if

        System.out.println("------Nested Exampals--------");

        int username = 12345;
        int passward = 78787878;

        if (username == 12345) {
            if (passward == 78787878) {

                System.out.println("username & passward match");
                System.out.println("user looged in successfully");
            }

            System.out.println("----Exampal NO 2");
            //Nested if
            long acc = 456789852159L;
            long atmno = 123485217458L;
            short pass = 4568;

            if (acc == 456789852159L) {
                if (atmno == 123485217458L) {
                    if (pass == 456) {
                        System.out.println("acc + atmno + pass");
                        System.out.println("user can do transactions");
                    } else {
                        System.out.println("wrong pass");
                    }
                } else {
                    System.out.println("invalid atmno");
                }
            } else {
                System.out.println("acc not exist");
            }

            System.out.println("====================================");

//4.Ladder if else
            int marks = 75;

            if (marks>=70)
            {
                System.out.println("Grade A");
            } else if (marks>=60)
            {
                System.out.println("Grade B");
            } else if (marks>=50)
            {
                System.out.println("Grade C");
            } else if (marks>=45)
            {
                System.out.println("Grade D");
            }
        }
        System.out.println("=====================================");

        //5.Switch cases




    }

}

