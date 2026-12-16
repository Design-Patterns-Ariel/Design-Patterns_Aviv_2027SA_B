package FacadeAndPrototype.Prototype;

import java.util.Random;

public class PT {
    public static void main(String[] args) {

//        A a = new A(1);
//        A b = new B(1, 2);
//        C c = new C(1, 2, 3);
//        A d = new D(1, 2, 3, 4);
//
//        B b1 = new B(5, 6);
//        B c1 = new C(5, 6, 7);
//        B d1 = new D(5, 6, 7, 8);
//
//        C c2 = new C(9, 10, 11);
//        C d2 = new D(9, 10, 11, 12);
//
//        D d3 = new D(13, 14, 15, 16);
//
//        a.func();
//        b.func();
//        c.func();
//        d.func();
//
//        b1.func();
//        c1.func();
//        d1.func();
//
//        c2.func();
//        d2.func();
//
//        d3.func();
//
//        A aCopy;
//        if (a instanceof A)
//            aCopy = new A(a.a);
//
//        A cCopy;
//        if (c instanceof A) {
//            cCopy = new A(c.a);
//        } else if (c instanceof B) {
//            cCopy = new B(c.a, c.b);
//        } else if (c instanceof C) {
//            cCopy = new C(c.a, c.b, c.c);
//        }
//
//
//


        A[] aArr = new A[10];
        for (int i = 0; i < aArr.length; i++) {
            int rnd =new Random().nextInt(1,5);
            switch (rnd) {
                case 1:
                    aArr[i] = new A(new Random().nextInt(5));
                    break;
                case 2:
                    aArr[i] = new B(new Random().nextInt(5), new Random().nextInt(5));
                    break;
                case 3:
                    aArr[i] = new C(new Random().nextInt(5), new Random().nextInt(5), new Random().nextInt(5));
                    break;
                case 4:
                    aArr[i] = new D(new Random().nextInt(5), new Random().nextInt(5), new Random().nextInt(5), new Random().nextInt(5));
                    break;
            }
        }
        for (int i = 0; i < aArr.length; i++) {
            System.out.println(aArr[i]);
        }

        A copyA = aArr[2].clone();
        System.out.println(copyA);

//        if(aArr[2] instanceof A) {
//            A copyA = new A(aArr[2]);
//            System.out.println(copyA);
//        }else if (aArr[2] instanceof B) {
//            A copyA = new B(aArr[2]);
//            System.out.println(copyA);
//        }else if (aArr[2] instanceof C) {
//            A copyA = new C(aArr[2]);
//            System.out.println(copyA);
//        }else if (aArr[2] instanceof D) {
//            A copyA = new D(aArr[2]);
//            System.out.println(copyA);
//        }
    }
}


class A implements Cloneable {
    protected int a;

    public A(int a) {
        this.a = a;
    }
    public A(A a) {
        this.a = a.a;
    }
    protected void func() {
        System.out.println(this.getClass());
    }


    protected A clone()  {
        return new A(this);
    }

    @Override
    public String toString() {
        return "A{" +
                "a=" + a +
                '}';
    }
}

class B extends A {
    protected int b;
    protected B clone()  {
        return new B(this);
    }
    public B(int a, int b) {
        super(a);
        this.b = b;
    }
    public B(B b) {
        super(b.a);
        this.b = b.b;
    }


    protected void func() {
        System.out.println(this.getClass());
    }

    @Override
    public String toString() {
        return "B{" +
                "b=" + b +
                ", a=" + a +
                '}';
    }
}

class C extends B {
    public C(int a, int b, int c) {
        super(a, b);
        this.c = c;
    }
    protected C clone()  {
         return new C(this);
    }
    public C(C c) {
        super(c.a, c.b);
        this.c = c.c;
    }
    protected int c;

    protected void func() {
        System.out.println(this.getClass());
    }

    @Override
    public String toString() {
        return "C{" +
                "c=" + c +
                ", b=" + b +
                ", a=" + a +
                '}';
    }
}

class D extends C {
    public D(int a, int b, int c, int d) {
        super(a, b, c);
        this.d = d;
    }
    public D(D d){
        super(d.a, d.b, d.c);
        this.d = d.d;
    }
    protected D clone(){
        return new D(this);
    }
    protected int d;

    protected void func() {
        System.out.println(this.getClass());
    }

    @Override
    public String toString() {
        return "D{" +
                "d=" + d +
                ", c=" + c +
                ", b=" + b +
                ", a=" + a +
                '}';
    }
}
