abstract class GeoObject{
    public abstract double getVolume();
}

class Cuboid extends GeoObject {
    public double length;
    public double width;
    public double height;

    @Override
    public double getVolume() {
        return length*width*height;
    }
}


class Sphere extends GeoObject {
    public double radius;

    @Override
    public double getVolume() {
        return (4.0/3)*Math.PI*radius*radius*radius;
    }
}

class Application {
    public double getTotalVolume(GeoObject[] objects) {
        double volumeSum = 0;

        for(GeoObject obj:objects) {
            volumeSum+=obj.getVolume();
        }
        return volumeSum;
    }
}

public class OCP{
    public static void main(String[] args) {
        GeoObject[] objects = new GeoObject[]{
            new Cuboid(){{
                length = 5; width = 10; height = 15;
            }},
            new Sphere(){{
                radius = 5;
            }}
        };
        Application app = new Application();
        System.out.println("Total Volume: " + app.getTotalVolume(objects));
    }
}