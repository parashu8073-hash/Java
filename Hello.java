class Hello {
  public static void main(String a[]) {
    // float marks = 6.5f;

    // byte by = 127;
    // short sh = 558;
    // long l = 5854l;
    // float f = 5.8f;
    // double d = 5.8;
    // char c = 'k';
    // boolean b = true;

    // int num1 = 3;
    // int num2 = 5;
    // int result = num1 + num2;
    // System.out.println(num1 + num2);
    // System.out.println(result);
    // System.out.print(8 + 7);


    //literals

    // int num1 = 0b101;
    // System.out.println(num1);

    // int num = 0x7E;
    //  System.out.println(num);

    // int num2 = 10_00_00_000;
    // System.out.println(num2);

    // double num3 = 56;
    // System.out.println(num3);

    // double num4 = 12e10;
    // System.out.println(num4);

    // // boolean num5 = 1;              // error occures beacuse incompatible types: int cannot be converted to boolean
    // // System.out.println(num5);

    // char c = 'a';
    // System.out.println(c);

    // char C = 'a';
    // C++;
    // System.out.println(C);

    //type conversion and casing

    byte b = 127;
    int c = b;
    System.out.println(c);

    int d = 12;
    // byte k = d;        // error : incompatible types: possible lossy conversion from int to byte
    // System.out.println(k);

    int e = 12;
    byte l = (byte)e;
    System.out.println(l);

    int i = 257;
    byte j = (byte)i;
    System.out.println(j);

    // float f = 5.6f;
    // int t = f;      // error : incompatible types: possible lossy conversion from float to int 
    // System.out.println(t);

    float g = 5.6f;
    int m = (int)g;
    System.out.println(m);

    // type promotion

    byte n = 10;
    byte p = 30;
    int result = n * p;
    System.out.println(result);
  } 
}