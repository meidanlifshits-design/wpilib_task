package frc.robot.subsystems.ClawArmSubSystem;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.subsystems.ClawArmSubSystem.ClawArmIO.ClawArmIOInputs;

 



public class ClawArm extends SubsystemBase{
    public enum ClawArmSystemState {
        IDLE,
        GAPE,
        SNAP
    }
    
    private ClawArmSystemState wantedSystemState = ClawArmSystemState.IDLE;
    private ClawArmSystemState currentSystemState = ClawArmSystemState.IDLE;
    private final ClawArmIO io;
    private ClawArmIOInputs inputs = new ClawArmIOInputs();
    public ClawArm(ClawArmIO io){
        this.io = io;
    }

    @Override
    public void periodic() {
        SmartDashboard.putNumber("claw motor voltage",inputs.clawMotorVoltage);
        SmartDashboard.putNumber("claw motor velocity",inputs.clawMotorVelocity);
        SmartDashboard.putNumber("claw motor position",inputs.clawMotorPosition);
        
        
        currentSystemState = handleStateTransition();
        io.updateInputs(inputs);
        switch(currentSystemState){
            case IDLE:
                System.out.println("claw arm system is IDLE");
                break;
            case GAPE:
                System.out.println("claw arm system is GAPE");
                if (inputs.clawMotorPosition<10){
                    io.setClawMotorSpeed(8);
                }
                else{
                    io.setClawMotorSpeed(0);
                }
                break;
            case SNAP:
                System.out.println("claw arm ystem is SNAP");
                if (inputs.clawMotorPosition>0){
                    io.setClawMotorSpeed(-5);
                }
                else{
                    io.setClawMotorSpeed(0);
                }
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






