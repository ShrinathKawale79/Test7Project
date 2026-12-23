public class ArrayExampals {

    public static void main(String[] args) {

        //1.Array Declaration & Initalization Exampals  ....int a = 12;

        int a[] = {10, 20, 23, 45, 89}; //size =5 & Index = 0,1,2,3,4  //1st Method you have to use

        char[] b = {'@', 'F', 'H'}; //size = 3

        //Read from array i.e. use of array
        int result = a[2] + a[3];  //23 + 45
        System.out.println(result); //68

        System.out.println(a[1]); // 20
        System.out.println(a[4]);  //89

        int c = a[1] + a[4];
        System.out.println(c);

        int x = a[0] + a[1];
        System.out.println(x);

        // In that case multiple Data Store in same program & if program is fixed then size is not changed
        //Index calculate = Size-1 eg. size=5 / index-0,1,2,3,4,5
        //Size found out in this method

        System.out.println("====================01============================");
        //2.Arry Declation Only Exampals ....int a; a=5;
        String d[] = new String[4]; // size=4 ......This Type method you use
        boolean[] e = new boolean[4];//size=4  ....Index 0,1,2,3

        //Assigning value to array after declaration

        d[2] = "Test";
        d[0] = "Auto";
        d[1] = "Java";
        d[3] = "Core Java";

        e[0] = true;
        e[1] = false;
        e[2] = true;
        //e[3] is not assign then it will be default/raw value

        //value added on same index which used at the time of assignment
        // d[3] is not assign so it take default value i.e. null for string
        System.out.println(d[0] + "," + d[1]+ ","+d[2]+","+d[3]);

        System.out.println(e[0]+","+e[1]+","+e[2]+","+e[3]);


        System.out.println("=====================02======================");







    }

}
