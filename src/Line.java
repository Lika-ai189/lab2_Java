public class Line {
    private Point start;
    private Point end;

    // Конструктор 1 (из 2.1 и 4.2): по двум точкам
    public Line(Point start, Point end) {
        this.start = start;
        this.end = end;
    }

    // Конструктор 2 (из 4.2): по четырём числам
    public Line(double x1, double y1, double x2, double y2) {
        this.start = new Point(x1, y1);
        this.end = new Point(x2, y2);
    }

    public Point getStart() { return start; }
    public void setStart(Point start) { this.start = start; }
    public Point getEnd() { return end; }
    public void setEnd(Point end) { this.end = end; }

    // Задача 5.3: длина линии, округлённая до целого
    public int distance() {
        double dx = end.getX() - start.getX();
        double dy = end.getY() - start.getY();
        return (int) Math.round(Math.sqrt(dx * dx + dy * dy));
    }

    @Override
    public String toString() {
        return "Линия от " + start + " до " + end;
    }
}
