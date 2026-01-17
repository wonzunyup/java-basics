package EX.week04;

class Line {

    int length;

    public Line(int l) {
        this.length = l;
    }

    public boolean isSameLine(Line l) {
        return (this.length == l.length);
    }
}

public class LineTest {
    public static void main(String[] args) {
        Line a = new Line(1);
        Line b = new Line(1);

        System.out.println(a.isSameLine(b));
        System.out.println(a == b);
    }
}
