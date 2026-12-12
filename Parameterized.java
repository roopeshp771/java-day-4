class Boss{
    int a;
    String str;
    Boss(int age, String reo){
        a = age;
        str = reo;
    }
}
class Parameterized{
    public static void main(String[] arge){
        Boss n =new Boss(23,"roopesh");
        System.out.println("Age:"+n.a+" Name:"+n.str);
    }
}
