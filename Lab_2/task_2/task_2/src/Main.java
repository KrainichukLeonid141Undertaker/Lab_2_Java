
public class Main {

    public static class Cube {
        private double edge;

        public Cube(double edge) {
            this.edge = edge;
        }

        public double getSurfaceArea() {
            return 6 * edge * edge;
        }

        public double getVolume() {
            return edge * edge * edge;
        }

        public double getSpaceDiagonal() {
            return edge * Math.sqrt(3);
        }

        public double getEdge() {
            return edge;
        }

        public void setEdge(double edge) {
            this.edge = edge;
        }

        @Override
        public String toString() {
            return "Cube with edge length: " + edge;
        }
    }
    public static void main(String[] args) {

        Cube cube = new Cube(5.0);
        System.out.println(cube);
        System.out.println("Surface Area: " + cube.getSurfaceArea());
        System.out.println("Volume: " + cube.getVolume());
        System.out.println("Space Diagonal: " + cube.getSpaceDiagonal());
    }
}