package EX.week12;

class RecentStorage<T> {
    private T item = null;
    public void store(T item) { this.item = item; }
    public T recall() {
        if (item == null) {
            System.out.println("값이 없습니다.");
            return null;
        }
        return item;
    }
    boolean isEmpty() { return item == null; }
}

class Person {
    private String name;
    public Person(String name) { this.name = name; }
    public String toString() { return "Person: " + name; }
}

public class sol3 {
    public static void main(String[] args) {
        RecentStorage<String> stringStorage = new RecentStorage<>();
        System.out.println("비어있나요? " + stringStorage.isEmpty());
        stringStorage.store("Hello");
        System.out.println("저장된 값: " + stringStorage.recall());

        RecentStorage<Integer> intStorage = new RecentStorage<>();
        intStorage.store(123);
        System.out.println("숫자: " + intStorage.recall());

        RecentStorage<Person> personStorage = new RecentStorage<>();
        personStorage.store(new Person("류준수"));
        System.out.println("사람 : " + personStorage.recall());

        RecentStorage<Double> empty = new RecentStorage<>();
        empty.recall();
    }
}
