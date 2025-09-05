package utils;

public class MyObject2 {

    private int intVal;

    public MyObject2(int intVal) {
        this.intVal = intVal;
    }

    public MyObject2() {
    }

    public int getIntVal() {
        return intVal;
    }

    public void setIntVal(int intVal) {
        this.intVal = intVal;
    }

    public String getStrVal() {
        return Integer.toString(intVal);
    }

    @Override
    public String toString() {
        return "MyObject2{" +
                "intVal=" + intVal +
                '}';
    }
}