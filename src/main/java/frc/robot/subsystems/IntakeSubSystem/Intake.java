package frc.robot.subsystems.IntakeSubSystem;

import edu.wpi.first.wpilibj.Alert;
import edu.wpi.first.wpilibj.Alert.AlertType;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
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
    private final Alert rollerLowVoltAlert = new Alert("roller has low voltage", AlertType.kWarning);
    private final Alert openingMotorLowVoltAlert = new Alert("opening motor has low voltage", AlertType.kWarning);
    private final IntakeIO io;
    private IntakeIOInputs inputs = new IntakeIOInputs();

    public Intake(IntakeIO io){
        this.io = io;
        
    }

    @Override
    public void periodic() {
        SmartDashboard.putNumber("opening motor voltage", inputs.openingMotorVoltage);
        SmartDashboard.putNumber("roller voltage", inputs.rollerVoltage);
        SmartDashboard.putNumber("opening motor velocity", inputs.openingMotorVelocity);
        SmartDashboard.putNumber("roller velocity", inputs.rollerVelocity);
        SmartDashboard.putNumber("opening motor position", inputs.openingMotorPosition);
        SmartDashboard.putNumber("roller position", inputs.rollerPosition);
        
        io.updateInputs(inputs);
        currentSystemState = handleStateTransition();
        rollerLowVoltAlert.set(inputs.rollerVoltage<4 && inputs.rollerVoltage>0);
        openingMotorLowVoltAlert.set(inputs.openingMotorVoltage<4 && inputs.openingMotorVoltage>0);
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









