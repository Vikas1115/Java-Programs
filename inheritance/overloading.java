public class overloading {
    void add(int a,int b){
       int c=a+b;
       System.out.println(c);
    }
    void add(int a,int b, int c){
        int d= a+b+c;
        System.out.println(d);
    }
    public static void main(String[] args) {
        overloading o1 =new overloading();
        o1.add(10,20);
        o1.add(10,20,30);
    }
}
