package EX.week10;

abstract class AIArtist {
    public String name;
    abstract void drawStyle();
    public void signArtwork() { System.out.println("Created by AIArtist");}
}

class CubistArtist extends AIArtist {
    public CubistArtist(String name)  {this.name = name;}
    public void drawStyle() { System.out.println("Cubist Style"); }
}

class ImpressionistArtist extends AIArtist {
    public ImpressionistArtist(String name) {this.name = name;}
    public void drawStyle() { System.out.println("Impressionist style");}
}

public class sol1 {
    public static void main(String[] args) {
        CubistArtist c = new CubistArtist("Picasso");
        ImpressionistArtist i = new ImpressionistArtist("Monet");

        c.drawStyle();
        c.signArtwork();

        i.drawStyle();
        i.signArtwork();
    }
}
