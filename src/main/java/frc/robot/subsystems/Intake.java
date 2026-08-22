package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Intake extends SubsystemBase {
    boolean isOpen = false;
    public void periodic() {
        if (isOpen){
            System.out.println("system is open");
        }
        if (! isOpen){
            System.out.println("system is close");
        }
    }
    public void open() {
        isOpen = true;
    }
    public void close() {
        isOpen = false;
    }
}
