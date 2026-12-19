class DataTypes{
    public static void main(String[] args) {
        System.out.println("Hello World");

        //Numbers

        byte num1 = 45;  //1 Byte
        System.out.println(num1);
        short num2 = 456; // 2 Byte
        System.out.println(num2);
        int num3 = 458696; //4 Byte
        System.out.println(num3);
        long num4 = 4652131256656656l; //8 Byte
        System.out.println(num4);

        //Default Data Type on any whole number in Java is Integer
        //Recommanded
        int age = 18;
        System.out.println(age);

        //Whenever we perform any operation in whole number we get result in Integer
        byte a = 45;
        byte b = 15;
        // byte c = a+b // This is Error cause a+b will have return type integer
        System.out.println(a+b);

        //Characters
  
        char c = 'A'; //2 Bytes , Follows Unicode format
        System.out.println(c);

        //Boolean => Size not declare in java docs

        boolean flag = true;
        boolean noflag = false;
        System.out.println(flag);
        System.out.println(noflag);

        //Real Number
        float num5 = 45.56f; // 4 Bytes IEEE single precision
        //Recommanded and also more precise
        double num6 = 45.56f; // 8 Bytes IEEE double format and also this is default real number type
        System.out.println(num5);
        System.out.println(num6);

        int num7 = 12;
        int num8 = 5;
        float ans = num7/num8;
        System.out.println(ans); //Truncation of value because int not store decimal value
    }
}