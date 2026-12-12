class flag {
    int age;
    String name;
    void setAge(int a){
        age = a;
    }
    int getAge(){
        return age;
    }
}
class GetSet{
    public static void main(String[] args){
        flag obj  = new flag();
        obj.setAge(25);
        System.out.println(obj.getAge());
    }
}
