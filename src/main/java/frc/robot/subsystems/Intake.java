package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Intake extends SubsystemBase {
    public enum IntakeSystemState {
        IDLE,
        OPEN,
        CLOSE
    }
    private IntakeSystemState wantedSystemState = IntakeSystemState.IDLE;
    private IntakeSystemState currentSystemState = IntakeSystemState.IDLE;

    @Override
    public void periodic() {
        currentSystemState = handleStateTransition();

        switch(currentSystemState){
            case IDLE:
                System.out.println("intake system is IDLE");
                break;
            case OPEN:
                System.out.println("intake system is OPEN");
                break;
            case CLOSE:
                System.out.println("intake system is CLOSE");
                break;
        }
    }
    private IntakeSystemState handleStateTransition(){
        return wantedSystemState;
    }
    public void setWantedSystemState(IntakeSystemState wantedSystemState){
        this.wantedSystemState = wantedSystemState;
    }
}









