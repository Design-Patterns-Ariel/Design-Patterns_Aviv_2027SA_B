public class Main {

    static void main() {
        A a = new A();
        A ab = new B();
        A ac = new C();
        B b = new B();
        B bc = new C();
        C c = new C();
//        test(a);
        test(b);

//        test(bc);
//        test(c);
//        test(ac);
    }

    static void test(A a){
        a.a();
    }
}

class A {
    void a(){}
}
class B extends A{
    void b(){}
}
class C extends  B {
    void c(){};
}