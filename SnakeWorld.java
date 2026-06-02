import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class MyWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class SnakeWorld extends World
{
    public SnakeWorld()
    {   
        super(40, 30, 25); 
        prepare();
        Greenfoot.setSpeed(35);
    }
    public void GameOver()
    {
        addObject(new Over(), 19, 14);
        showText("Game Over", 19, 12);
        int size = getObjects(Snake.class).size();
        showText("Snake Length: "+size, 19, 14);
        Button restart = new Button("Restart");
        addObject(restart,19, 20);
    }
    private void prepare()
    {
        Counter timer = new Counter("Time: ");
        addObject(timer,2,1);
        Apple apple = new Apple();
        addObject(apple,7,5);
        SnakeHead snakeHead = new SnakeHead(timer);
        addObject(snakeHead,21,13);
    }
}
