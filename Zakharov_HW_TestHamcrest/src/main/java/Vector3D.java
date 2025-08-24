public class Vector3D {

    private double x;
    private double y;
    private double z;

    public Vector3D(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getZ() {
        return z;
    }

    public double[] getVector() {
        return new double[]{x, y, z};
    }

    public Vector3D add(Vector3D vector2) {
        return new Vector3D(x + vector2.getX(), y + vector2.getY(), z + vector2.getZ());
    }

    public Vector3D subtract(Vector3D vector2) {
        return new Vector3D(x - vector2.getX(), y - vector2.getY(), z - vector2.getZ());
    }

    public Vector3D multiply(double alpha) {
        return new Vector3D(x * alpha, y * alpha, z * alpha);
    }

    public double scalarMultiply(Vector3D vector2) {
        return x * vector2.getX() + y * vector2.getY() + z * vector2.getZ();
    }

    public double module() {
        return Math.sqrt(x * x + y * y + z * z);
    }

    @Override
    public String toString() {
        return x + "; " + y + "; " + z;
    }
}
