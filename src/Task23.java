public class Task23 {
    private final String title;

    public Task23() {
        this.title = "Начало отсчёта";
    }

    // ? super Point3D позволяет передать Box<Point3D> и Box<Object>.
    public void putOrigin(Box<? super Point3D> box, Point3D point) {
        @SuppressWarnings("unchecked")
        Box<Object> compatibleBox = (Box<Object>) box;
        compatibleBox.put(point);
    }

    @Override
    public String toString() {
        return "Task23{" + title + "}";
    }
}
