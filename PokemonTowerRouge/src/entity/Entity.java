package entity;

import java.awt.image.BufferedImage;

public class Entity {
    public int worldX, worldY;
    public int speed;
    //public BufferedImage up1, up2, down1, down2, left1, left2, right1, right2;
    public BufferedImage uprest, up1, up2, downrest, down1, down2, leftrest, left1, left2, rightrest, right1, right2;
    public String direction;
    
    public int spriteCounter = 0;
    public int spriteNum = 1;
}

//Use https://www.pokeos.com/archive/assets/e for the pokemon assets