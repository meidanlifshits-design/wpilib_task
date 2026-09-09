package frc.robot.subsystems.ClawArmSubSystem;

public interface ClawArmIO {
    default void setClawMotorSpeed(double speed){}
    default void updateInputs(ClawArmIOInputs inputs){}

    public class ClawArmIOInputs{
        public double clawMotorPosition = 0.0;
        public double clawMotorVelocity = 0.0;
        public double clawMotorVoltage = 0.0;
        public double clawMotorStatorCurrent = 0.0;
        public double clawMotorSupplyCurrent = 0.0;
        public double clawMotorTemperature = 0.0;
        public boolean clawMotorIsConnected = false;
    }
    
}
