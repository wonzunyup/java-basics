package chap05.sec04;

public class EnumDemoTwo {
    public static void main(String[] args) {
        Gender gender = Gender.FEMALE;
        if (gender == Gender.MALE)
            System.out.println(Gender.MALE + "은 병역 의무가 있다.");
        else
            System.out.println(Gender.FEMALE + "은 병역 의무가 없다.");

        for(Gender g : Gender.values())
            System.out.println(g.name());

        // println에 toString이 오버라이드 되어있어 문자열로 변환된 후 출력되기 때문에
        System.out.println(Gender.valueOf("MALE"));
    }

    enum Gender {
        MALE("남성"), FEMALE("여성");

        private String s;

        Gender(String s) {
            this.s = s;
        }

        // println에서 gender를 호출할 때 override되어 s를 반환
        public String toString() {
            return s;
        }
    }
}

