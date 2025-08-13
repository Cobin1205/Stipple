import processing.core.PApplet;
import java.lang.Math;

public class Dot {
    public final float homeX;
    public final float homeY;
    public float x;
    public float y;
    public  float xVel;
    public float yVel;
    private int r;
    private int g;
    private int b;
    private int radius;
    PApplet prc;

    public static String mode = "image";

    public Dot(PApplet prc, float homeX, float homeY, int radius, int r, int g, int b){
        this.prc = prc;
        this.homeX = homeX;
        this.homeY = homeY;
        this.x = homeX;
        this.y = homeY;
        this.r = r;
        this.g = g;
        this.b = b;
        this.radius = radius;
        this.xVel = prc.random(-3f, 3f);
        this.yVel = prc.random(-3f, 3f);
    }

    public void update(){

        if(mode.equals("image")){
            x = prc.lerp(x, homeX, 0.1f);
            y = prc.lerp(y, homeY, 0.1f);
        }

        else if(mode.equals("move")){
            /*if(x <= 0){
                x = 0;
                xVel *= -1;
            }
            else if(x >= prc.width){
                x = prc.width;
                xVel *= -1;
            }
            if(y <= 0){
                y = 0;
                yVel *= -1;
            }
            else if(y >= prc.height){
                y = prc.height;
                yVel *= -1;
            }*/

            x += xVel;
            y += yVel;
        }

        prc.fill(r, g, b);
        prc.strokeWeight(0);
        prc.ellipse(x, y, radius, radius);
    }
}
