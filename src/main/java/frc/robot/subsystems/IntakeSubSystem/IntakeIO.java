package frc.robot.subsystems.IntakeSubSystem;



public interface IntakeIO {
    default void setRollerSpeed(double speed) {}
    default void setOpeningMotorSpeed(double speed) {}
    default void updateInputs(IntakeIOInputs inputs) {}
    
    public class IntakeIOInputs {
        public double rollerPosition = 0.0;
        public double rollerVelocity = 0.0;
        public double rollerVoltage = 0.0;
        public double rollerStatorCurrent = 0.0;
        public double rollerSupplyCurrent = 0.0;
        public double rollerTemperature = 0.0;
        public boolean rollerIsConnected = false;
        
        public double openingMotorPosition = 0.0;
        public double openingMotorVelocity = 0.0;
        public double openingMotorVoltage = 0.0;
        public double openingMotorStatorCurrent = 0.0;
        public double openingMotorSupplyCurrent = 0.0;
        public double openingMotorTemperature = 0.0;
        public boolean openingMotorIsConnected = false;
    }
    
} 
    

