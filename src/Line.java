public class Line {
    private Point start;
    private Point end;

    // Конструктор с точками (требование 4.2)
    public Line(Point start, Point end) {
        this.start = start;
        this.end = end;
    }

    // Конструктор с четырьмя числами (требование 4.2)
    public Line(int x1, int y1, int x2, int y2) {
        this.start = new Point(x1, y1);
        this.end = new Point(x2, y2);
    }

    public Point getStart() {
        return start;
    }

    public void setStart(Point start) {
        this.start = start;
    }

    public Point getEnd() {
        return end;
    }

    public void setEnd(Point end) {
        this.end = end;
    }

    // Длина линии, округлённая до целого (требование 5.3)
    public int distance() {
        int dx = end.getX() - start.getX();
        int dy = end.getY() - start.getY();
        return (int) Math.round(Math.sqrt(dx * dx + dy * dy));
    }

    @Override
    public String toString() {
        return "Линия от {" + start.getX() + ";" + start.getY()
                + "} до {" + end.getX() + ";" + end.getY() + "}";
    }
}
