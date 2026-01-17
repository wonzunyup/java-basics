package chap10.sec01;

interface Mathematical {
    double calculate(double d);
}

interface Pickable {
    char pick(String s, int i);
}

interface Computable {
    int compute(int x, int y);
}

class Utils {
    int add(int a, int b) { return a + b; }
}

public class MethodRefDemo {
    public static void main(String[] args) {
        Mathematical m;
        Pickable p;
        Computable c;

        m = Math::abs; // 정적 메서드 참조 -> 시그니처가 같아서 대입 가능
        System.out.println(m.calculate(-50.3));

        p = String::charAt; // 인스턴스 메서드 참조
        // pick의 첫번째 매개변수가 this.역할
        System.out.println(p.pick("안녕, 인스턴스 메서드 참조!", 4));

        Utils utils = new Utils();
        c = utils::add;
        System.out.println(c.compute(20, 30));

    }
}
