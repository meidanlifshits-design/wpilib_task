package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.subsystems.ClawArmSubSystem.ClawArm;
import frc.robot.subsystems.ClawArmSubSystem.ClawArm.ClawArmSystemState;
import frc.robot.subsystems.IntakeSubSystem.Intake;
import frc.robot.subsystems.IntakeSubSystem.Intake.IntakeSystemState;

public class SuperStructure extends SubsystemBase {
    // Intake intake = new Intake();
    // ClawArm clawArm = new ClawArm();
    private final Intake intake;
    private final ClawArm clawArm;
    public SuperStructure(Intake intake,ClawArm clawArm){
        this.intake = intake;
        this.clawArm = clawArm;
    }
    


    public enum SuperState {
        IDLE,
        OPEN,
        CLOSE,
        GAPE,
        SNAP
    }
    private SuperState wantedState = SuperState.IDLE;
    private SuperState currentState = SuperState.IDLE;

    @Override
    public void periodic(){
        currentState = handleStateTransition();
        switch(currentState) {
            case IDLE:
                intake.setWantedSystemState(IntakeSystemState.IDLE);
                clawArm.setWantedSystemState(ClawArmSystemState.IDLE);
                break;
            case OPEN:
                intake.setWantedSystemState(IntakeSystemState.OPEN);
                clawArm.setWantedSystemState(ClawArmSystemState.IDLE);
                break;
            case CLOSE:
                intake.setWantedSystemState(IntakeSystemState.CLOSE);
                clawArm.setWantedSystemState(ClawArmSystemState.IDLE);
                break;
            case GAPE:
                intake.setWantedSystemState(IntakeSystemState.IDLE);
                clawArm.setWantedSystemState(ClawArmSystemState.GAPE);
                break;
            case SNAP:
                intake.setWantedSystemState(IntakeSystemState.IDLE);
                clawArm.setWantedSystemState(ClawArmSystemState.SNAP);
                break;
        }
    }
    private SuperState handleStateTransition() {
        return wantedState;
    }
    public void setWantedState(SuperState wantedState){
        this.wantedState = wantedState;
    }
}

