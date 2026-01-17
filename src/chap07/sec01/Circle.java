package chap07.sec01;

class Circle extends Shape {
    int radius;

    public Circle(int radius) { this.radius = radius; }

    public void draw() { System.out.println("원을 그리다."); } // 구현부

    public double findArea() { return pi * radius * radius; } // 오버라이딩
}
