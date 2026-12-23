public class MethodExampals2 {

    static int addition(int a, int b) {//..........1.User Define method

        int c = a + b;
        return c;//.........compalsary for that type method

    }

    public static void main(String[] args) { //2.main method
        int result = addition(12, 45);

        result = addition(78, result);//...1
        result = addition(69, result);//...2
        result = addition(335, result);//..3
        result = addition(89, result);//...4
        result = addition(78, result);//...5
        result = addition(96, result);//...6......(multiple time you can use this method)
        result = addition(8, result);

        System.out.println("Result = " + result);//......println statement

    }


}
  //Note:-
//1.Use this case when you have to revised addition number in sequence result(multiple type result)
//2.1st result addition a + b then that result add in next result number
// result 1 is 12+45=57 &
//3.previous result addition add in current result & that continuous flow till last result
//4.Final result is Total addition of all result
//5.work like calculator addition of multiple number




//Syallabus cover for mock interview up to till
//1.Variable
//2.Data Type
//3.Oprators in java
//4.Conditional statement(if,else,Nested if,Ladder If,
//5.Loops in java & Star Loops
//6.Methods in java


