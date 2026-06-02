import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class SnakeHead here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class SnakeHead extends Snake
{
    private Snake end = null;
    
    private Counter time;
    
    public SnakeHead (Counter c)
    {
        time = c;
    }
    
    public void act()
    {
        if (!worldStopped)
        {
            slither();
            checkKeys();
            move(1);
            ouch(); //check for crossing over
            eatApple();
            time.add(1);
        }
    }

    private void checkKeys()
    {
        int rot=getRotation();
        if ((rot!=90 || end==null) && Greenfoot.isKeyDown("w"))
            setRotation(270);
        if ((rot!=270 || end==null) && Greenfoot.isKeyDown("s"))
            setRotation(90);
        if ((rot!=0 || end==null) && Greenfoot.isKeyDown("a"))
            setRotation(180);
        if ((rot!=180 || end==null) && Greenfoot.isKeyDown("d"))
            setRotation(0);
    }

    private void eatApple()
    {
        Apple a1 = (Apple) getOneIntersectingObject(Apple.class);
        if (a1!=null)
        {
            a1.jump();
            Snake tail = new SnakeTail();
            getWorld().addObject(tail, getX(), getY());
            if (end==null)
                end = this;
            tail.addLeader(end);
            end=tail;
        }
    }

    private void ouch()
    {
        if (isAtEdge())
        {
            worldStopped=true;
            ((SnakeWorld)getWorld()).GameOver();
        }
        if (getIntersectingObjects(SnakeTail.class).size()>2)
        {
            worldStopped=true;
            ((SnakeWorld)getWorld()).GameOver();
        }
    }
}
