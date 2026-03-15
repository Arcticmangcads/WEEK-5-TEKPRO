public class GenericsType<T> {

    private T t;

    public T get() {
        return this.t;
    }

    public void set(T t1) {
        this.t = t1;
    }

    public static void main(String args[]) {
        GenericsType<String> type = new GenericsType<>();
        type.set("Java"); // valid

        GenericsType<Integer> type1 = new GenericsType<>(); // parameterized type
        type1.set(10); // valid and autoboxing support
    }
}
