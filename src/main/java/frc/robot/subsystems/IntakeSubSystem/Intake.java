package frc.robot.subsystems.IntakeSubSystem;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.subsystems.IntakeSubSystem.IntakeIO.IntakeIOInputs;

public class Intake extends SubsystemBase {
    public enum IntakeSystemState {
        IDLE,
        OPEN,
        CLOSE
    }
    private IntakeSystemState wantedSystemState = IntakeSystemState.IDLE;
    private IntakeSystemState currentSystemState = IntakeSystemState.IDLE;
    private final IntakeIO io;
    private IntakeIOInputs inputs = new IntakeIOInputs();

    public Intake(IntakeIO io){
        this.io = io;
        
    }

    @Override
    public void periodic() {
        io.updateInputs(inputs);
        currentSystemState = handleStateTransition();

        switch(currentSystemState){
            case IDLE:
                System.out.println("intake system is IDLE");
                break;
            case OPEN:
                if (inputs.openingMotorPosition<6){
                    io.setOpeningMotorSpeed(5);
                }
                else{
                    io.setOpeningMotorSpeed(0);
                }
                io.setRollerSpeed(20);
                System.out.println("intake system is OPEN");

                break;
            case CLOSE:
                if (inputs.openingMotorPosition>0){
                    io.setOpeningMotorSpeed(-5);
                }
                else{
                    io.setOpeningMotorSpeed(0);
                }
                io.setRollerSpeed(0);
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









