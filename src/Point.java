public class Point {
    private double x;
    private double y;

    // Задание 4.1: точку можно создать только с указанием обеих координат X и Y.
    // Конструктор без параметров не предусмотрен.
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() { return x; }
    public void setX(double x) { this.x = x; }
    public double getY() { return y; }
    public void setY(double y) { this.y = y; }

    private String formatNumber(double value) {
        return value == (long) value ? String.valueOf((long) value) : String.valueOf(value);
    }

    @Override
    public String toString() {
        return "{" + formatNumber(x) + ";" + formatNumber(y) + "}";
    }
}
