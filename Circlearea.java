class east {
    double r;
    east(double in){
        r = in;
    }
}
class Circlearea{
    public static void main(String[] args){
        east obj = new east(5);
        System.out.println("Area:"+(3.14*obj.r*obj.r));
    }
}