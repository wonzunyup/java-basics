package chap02.sec05;

public class BitOperatorDemo {
    public static void main(String[] args) {
        System.out.printf("%x\n", 0b0101 & 0b0011); // 0b0001 = 1
        System.out.printf("%x\n", 0b0101 | 0b0011); // 0b0111 = 7
        System.out.printf("%x\n", 0b0101 ^ 0b0011); // 0b0110 = 6
        System.out.printf("%x\n", (byte) ~0b00000001); // 1111 1110 = fe
        System.out.printf("%x\n", 0b0110 >> 2); // 0b0001 = 1
        System.out.printf("%x\n", 0b0110 << 2); // 0001 1000 = 0x18

        int i1 = -10; // 10 = 0000 1010, 2의 보수 => 0101 + 1 = 0110 / 1111 1111 1111 1111 1111 1111 1111 1010

        int i2 = i1 >> 1; // 1111 1111 1111 1111 1111 1111 1111 1011 = fffffffb
        int i3 = i1 >>> 1; // 0111 1111 1111 1111 1111 1111 1111 1011 = 7ffffffb

        System.out.printf("%x -> %d\n", i1, i1); // 0000 0000 0000 0000 0000 0000 0000 0101 + 1 = 0110 = -10
        System.out.printf("%x -> %d\n", i3, i3); // 0000 0000 0000 0000 0000 0000 0000 0100 + 1 = -0100 = -5
        System.out.printf("%x -> %d\n", i3, i3); // 2147483643
    }
}
