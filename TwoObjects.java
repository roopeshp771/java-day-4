class matrix {
    int age;
    String s;
    matrix(int a,String str){
        age = a;
        s = str;
    }
}
class TwoObjects{
public static void main(String[] args){
    matrix obj = new matrix(11,"ram");
    matrix obj1 = new matrix(22,"sitaram");
    System.out.println(obj.age+" "+obj.s);
    System.out.println(obj1.age+" "+obj1.s);
}
}
