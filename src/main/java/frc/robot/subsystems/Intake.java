package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Intake extends SubsystemBase {
    public enum SystemState {
        IDLE,
        OPEN,
        CLOSE
    }
    private SystemState wantedSystemState = SystemState.IDLE;
    private SystemState currentSystemState = SystemState.IDLE;

    @Override
    public void periodic() {
        currentSystemState = handleStateTransition();

        switch(currentSystemState){
            case IDLE:
                System.out.println("System is IDLE");
                break;
            case OPEN:
                System.out.println("System is OPEN");
                break;
            case CLOSE:
                System.out.println("System is CLOSE");
                break;
        }
    }
    private SystemState handleStateTransition(){
        return wantedSystemState;
    }
    public void setWantedSystemState(SystemState wantedSystemState){
        this.wantedSystemState = wantedSystemState;
    }
}









