import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class Apple extends Actor
{
    int time=0;
    public void jump()
    {
        boolean found=false;
        while (!found)
        {
            time++;
            int x = Greenfoot.getRandomNumber(getWorld().getWidth());
            int y = Greenfoot.getRandomNumber(getWorld().getHeight());
            if (getWorld().getObjectsAt(x, y, Snake.class).size()==0)
            {
                setLocation(x, y);
                found=true;
            }
        }
    }
}
