/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package utility;
import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

public class ClearScreenUtil {
    public static void clearScreen(){
        try{
            Robot robot = new Robot();
            robot.setAutoDelay(5);
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_L);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyRelease(KeyEvent.VK_L);

        }catch(AWTException e){
        }
    }
}
