package frc.robot.subsystems;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
 



public class ClawArm extends SubsystemBase{
    public enum ClawArmSystemState {
        IDLE,
        GAPE,
        SNAP
    }
    private ClawArmSystemState wantedSystemState = ClawArmSystemState.IDLE;
    private ClawArmSystemState currentSystemState = ClawArmSystemState.IDLE;

    @Override
    public void periodic() {
        currentSystemState = handleStateTransition();

        switch(currentSystemState){
            case IDLE:
                System.out.println("claw arm system is IDLE");
                break;
            case GAPE:
                System.out.println("claw arm system is GAPE");
                break;
            case SNAP:
                System.out.println("claw arm ystem is SNAP");
                break;
        }
    }
    private ClawArmSystemState handleStateTransition(){
        return wantedSystemState;
    }
    public void setWantedSystemState(ClawArmSystemState wantedSystemState){
        this.wantedSystemState = wantedSystemState;
    }





}






