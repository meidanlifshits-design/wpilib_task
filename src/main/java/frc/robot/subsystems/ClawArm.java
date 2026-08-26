package frc.robot.subsystems;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
 


public class ClawArm extends SubsystemBase{
    boolean isItOpen = false;
    public void periodic() {
        if (isItOpen){
            System.out.println("system is snaped");
        }
        if (! isItOpen){
            System.out.println("system is gaped");
        }
    }
    public void snap() {
        isItOpen = true;
    }
    public void gape() {
        isItOpen = false;
    }
    
}

