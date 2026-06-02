import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Snake here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Snake extends Actor
{
    private int prevX;
    private int prevY;
    private int prevRot;
    public boolean worldStopped = false;
    private Snake leader=null;

    public void addLeader(Snake s)
    {
        leader = s;        
    }

    public void slither()
    {
        prevX = getX();
        prevY = getY();
        prevRot = getRotation();
        if (leader!=null)
        {
            setLocation(leader.prevX, leader.prevY);
            setRotation(leader.prevRot);
        }
    }

    public void act()
    {
        if (!worldStopped)
        slither();
    }
}
