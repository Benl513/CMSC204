package threadLab;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JComponent;

/**
   This component draws two car shapes.
*/
public class CarPanel extends JComponent
{  
	private Car car1;
	private int x,y, delay;
	private CarQueue carQueue;
	private int direction;
	
	CarPanel(int x1, int y1, int d, CarQueue queue)
	{
		delay = d;
        x=x1;
        y=y1;
        car1 = new Car(x, y, this);
        carQueue = queue;
	}
	public void startAnimation()
	   {
	      class AnimationRunnable implements Runnable
	      {
	         public void run()
	         {
	            try
	            {
	               for(int i=0;i<10;i++)
	               {
	            	   direction = carQueue.deleteQueue();
	            	   
	            	   switch(direction)
	            	   {
	            	   		case 0:
	            	   			if(outBound(x, y - 10))
	            	   			{
	            	   				y += 10;
	            	   			}
	            	   			else
	            	   			{
	            	   				y -= 10;
	            	   			}
	            	   			break;
	            	   		case 1:
	            	   			if(outBound(x, y + 10))
	            	   			{
	            	   				y -= 10;
	            	   			}
	            	   			else
	            	   			{
	            	   				y += 10;
	            	   			}
	            	   			break;
	            	   		case 2:
	            	   			if(outBound(x + 10,y))
	            	   			{
	            	   				x -= 10;
	            	   			}
	            	   			else
	            	   			{
	            	   				x += 10;
	            	   			}
	            	   			break;
	            	   		case 3:
	            	   			if(outBound(x - 10,y))
	            	   			{
	            	   				x += 10;
	            	   			}
	            	   			else
	            	   			{
	            	   				x -= 10;
	            	   			}
	            	   			break;	
	            	   		default:
	            	   			System.out.println("invalid");
	            	   			break;
	            	   }
	            	   
	            	   repaint();
	            	   Thread.sleep(delay*1000);
	            	   
	               }
	            }
	            catch (InterruptedException exception)
	            {
	            	
	            }
	            finally
	            {
	            	
	            }
	         }
	      }
	      
	      Runnable r = new AnimationRunnable();
	      Thread t = new Thread(r);
	      t.start();
	   }
	
	private boolean outBound(int x, int y)
	{
		boolean xOutOfBound = true;
		boolean yOutOfBound = true;
		int xD = x + 60;
		int yD = y + 30;
		
		if((xD < getWidth()) && (yD < getHeight()))
		{
			xOutOfBound = false;
		}
		
		if((x >= 0) && (y >= 0))
		{
			yOutOfBound = false;
		}
		
		return ((xOutOfBound == true) || (yOutOfBound == true));
	}
	
   public void paintComponent(Graphics g)
   {  
      Graphics2D g2 = (Graphics2D) g;

      car1.draw(g2,x,y);    
   }
}