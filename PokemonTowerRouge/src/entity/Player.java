package entity;

//import java.awt.Color;
import java.awt.Graphics2D;
//import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import main.GamePanel;
import main.KeyHandler;

public class Player extends Entity{
    GamePanel gp;
    KeyHandler keyH;
    
    public final int screenX;
    public final int screenY;

    public Player(GamePanel gp, KeyHandler keyH){
        this.gp = gp;
        this.keyH = keyH;
        
        screenX = gp.screenWidth/2 - (gp.tileSize - 2);
        screenY = gp.screenHeight/2 - (gp.tileSize - 2);
        
        setDefaultValues();
        getPlayerImage();
    }
    public void setDefaultValues() {
    	//Where the player starts in the screen
        worldX = gp.tileSize * 1;
        worldY = gp.tileSize * 1;
        speed = 4;
        direction = "down";
    }
    public void getPlayerImage() {
    	try {
    		uprest = ImageIO.read(getClass().getResourceAsStream("/player/emerald_up_rest.png"));
    		up1 = ImageIO.read(getClass().getResourceAsStream("/player/emerald_up_1.png"));
    		up2 = ImageIO.read(getClass().getResourceAsStream("/player/emerald_up_2.png"));
    		downrest = ImageIO.read(getClass().getResourceAsStream("/player/emerald_down_rest.png"));
    		down1 = ImageIO.read(getClass().getResourceAsStream("/player/emerald_down_1.png"));
    		down2 = ImageIO.read(getClass().getResourceAsStream("/player/emerald_down_2.png"));
    		leftrest = ImageIO.read(getClass().getResourceAsStream("/player/emerald_left_rest.png"));
    		left1 = ImageIO.read(getClass().getResourceAsStream("/player/emerald_left_1.png"));
    		left2 = ImageIO.read(getClass().getResourceAsStream("/player/emerald_left_2.png"));
    		rightrest = ImageIO.read(getClass().getResourceAsStream("/player/emerald_right_rest.png"));
    		right1 = ImageIO.read(getClass().getResourceAsStream("/player/emerald_right_1.png"));
    		right2 = ImageIO.read(getClass().getResourceAsStream("/player/emerald_right_2.png"));
    		
    	} catch(IOException e) {
    		e.printStackTrace ();
    	}
    }
    public void update () {
    	
    	if(keyH.upPressed == true || keyH.downPressed == true || keyH.leftPressed == true || keyH.rightPressed == true ) {
    		
    		if(keyH.upPressed == true){
        		direction = "up";
                worldY -= speed;
            }
            else if(keyH.downPressed == true){
            	direction = "down";
                worldY += speed;
            }
            else if(keyH.leftPressed == true){
            	direction = "left";
                worldX -= speed;
            }
            else if(keyH.rightPressed == true){
            	direction = "right";
                worldX += speed;
            }
        	
        	spriteCounter++;
        	if(spriteCounter > 12) {
        		if(spriteNum == 1) {
        			spriteNum = 2;
        		}
        		else if(spriteNum == 2) {
        			spriteNum = 1;
        		}
        		spriteCounter = 0;
        	}
    	}
    	
    }
    public void draw (Graphics2D g2) {
    	//g2.setColor(Color.white);
        //g2.fillRect(x, y, gp.tileSize, gp.tileSize);
    	
    	BufferedImage image = null;
    	
    	switch(direction) {
    	case "up":
    		if(keyH.upPressed == true) {
    			if(spriteNum == 1) {
        			image = up1;
        		}
        		else if(spriteNum == 2) {
        			image = up2;
        		}
    		}
    		else {
    			image = uprest;
    		}
    		break;
    	case "down":
    		if(keyH.downPressed == true) {
    			if(spriteNum == 1) {
        			image = down1;
        		}
        		else if(spriteNum == 2) {
        			image = down2;
        		}
    		}
    		else {
    			image = downrest;
    		}
    		break;
    	case "left":
    		if(keyH.leftPressed == true) {
        		if(spriteNum == 1) {
        			image = left1;
        		}
        		else if(spriteNum == 2) {
        			image = left2;
        		}
    		}
    		else {
    			image = leftrest;
    		}
    		break;
    	case "right":
    		if(keyH.rightPressed == true) {
        		if(spriteNum == 1) {
        			image = right1;
        		}
        		else if(spriteNum == 2) {
        			image = right2;
        		}
    		}
    		else {
    			image = rightrest;
    		}
    		break;
    	}
    	g2.drawImage(image, screenX, screenY, gp.tileSize, gp.tileSize, null);
    }

}
