import javax.imageio.ImageIO;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.awt.Graphics2D;
import java.awt.Image;
import java.io.File;
import java.io.IOException;
import processing.core.PApplet;
import processing.core.PConstants;

import java.util.ArrayList;

// --------------- Controls ---------------------
// M - 'melt' image
// I - bring image back together
// S - experimental 'sort' mode

public class Main extends PApplet{

    File file;
    BufferedImage image;
    int width;
    int height;
    Dot d;
    ArrayList<Dot> dots;
    int index = 0;

    public void settings(){
        size(600, 600);
    }

    public void setup(){
        background(50);
        surface.setResizable(true);
        dots = new ArrayList<>();

        BufferedImage resizedImage = new BufferedImage(600, 600, BufferedImage.TYPE_INT_RGB);

        try {
            file = new File("resources/cat.jpg");
            BufferedImage image = ImageIO.read(file);
            Graphics2D g = resizedImage.createGraphics();
            g.drawImage(image.getScaledInstance(600, 600, Image.SCALE_SMOOTH), 0, 0, null);
            g.dispose();
        }
        catch(IOException e){System.out.println("Trouble reading file: " + e.getMessage());}

        width = resizedImage.getWidth();
        height = resizedImage.getHeight();

        for(int y = 0; y<height; y += 5){
            for(int x=0; x<width; x += 5){
                int rgb = resizedImage.getRGB(x, y);
                Color color = new Color(rgb);
                dots.add(new Dot(this, x, y, 3, color.getRed(), color.getGreen(), color.getBlue()));
            }
        }

        Dot.mode = "sort";

    }



    public void draw(){
        background(20);

        if(keyPressed){
            if(key == 'm') {Dot.mode = "move"; index=0;}
            else if(key == 'i') {Dot.mode = "image"; index=0;}
            else if(key == 's') {
                if(!Dot.mode.equals("sort")) index=0;
                Dot.mode = "sort";
            }
            System.out.println(Dot.mode);
        }



        for (Dot dot : dots) {
            dot.update();
        }


        if(Dot.mode.equals("sort")){
            Dot curDot = dots.get(index%dots.size());
            if((curDot.x < curDot.homeX+1 && curDot.x > curDot.homeX-1) && (curDot.y < curDot.homeY+1 && curDot.y > curDot.homeY-1)){
                index += 2;
            }
            else {
                curDot.x = lerp(curDot.x,curDot.homeX, 0.5f);
                curDot.y = lerp(curDot.y,curDot.homeY, 0.5f);
            }

            Dot nextDot = dots.get((index+1)%dots.size());
            if((nextDot.x < nextDot.homeX+1 && nextDot.x > nextDot.homeX-1) && (nextDot.y < nextDot.homeY+1 && nextDot.y > nextDot.homeY-1)){
                index += 2;
            }
            else {
                nextDot.x = lerp(nextDot.x,nextDot.homeX, 0.5f);
                nextDot.y = lerp(nextDot.y,nextDot.homeY, 0.5f);
            }
        }
    }

    public static void main(String[] args) {
        PApplet.main("Main");
    }
}