package frc.robot.subsystems.ClawArmSubSystem;

import com.ctre.phoenix6.BaseStatusSignal;
import com.ctre.phoenix6.hardware.TalonFX;

public class ClawArmIOCTRE implements ClawArmIO {
    protected final TalonFX clawMotor;
    private BaseStatusSignal clawMotorPositionSignal;
    private BaseStatusSignal clawMotorVelocitySignal;
    private BaseStatusSignal clawMotorVoltageSignal;
    private BaseStatusSignal clawMotorStatorCurrentSignal;
    private BaseStatusSignal clawMotorSupplyCurrentSignal;
    private BaseStatusSignal clawMotorTemperatureSignal;
    private BaseStatusSignal clawMotorIsConnectedSignal;
    private BaseStatusSignal[] clawSignals;
    public ClawArmIOCTRE(){
        clawMotor = new TalonFX(2);
        clawMotorPositionSignal = clawMotor.getPosition();
        clawMotorVelocitySignal = clawMotor.getVelocity();
        clawMotorVoltageSignal = clawMotor.getMotorVoltage();
        clawMotorStatorCurrentSignal = clawMotor.getStatorCurrent();
        clawMotorSupplyCurrentSignal = clawMotor.getSupplyCurrent();
        clawMotorTemperatureSignal = clawMotor.getDeviceTemp();
        
        clawSignals = new BaseStatusSignal[]{
            clawMotorPositionSignal,
            clawMotorVelocitySignal,
            clawMotorVoltageSignal,
            clawMotorStatorCurrentSignal,
            clawMotorSupplyCurrentSignal,
            clawMotorTemperatureSignal,
        };
    }
    @Override
    public void setClawMotorSpeed(double speed) {
        clawMotor.set(speed);
    }
    @Override
    public void updateInputs(ClawArmIOInputs inputs){
        BaseStatusSignal.refreshAll(clawSignals);
        inputs.clawMotorPosition = clawMotorPositionSignal.getValueAsDouble();
        inputs.clawMotorVelocity = clawMotorVelocitySignal.getValueAsDouble();
        inputs.clawMotorVoltage = clawMotorVoltageSignal.getValueAsDouble();
        inputs.clawMotorStatorCurrent = clawMotorStatorCurrentSignal.getValueAsDouble();
        inputs.clawMotorSupplyCurrent = clawMotorSupplyCurrentSignal.getValueAsDouble();
        inputs.clawMotorTemperature = clawMotorTemperatureSignal.getValueAsDouble();
        inputs.clawMotorIsConnected = clawMotor.isConnected();
    }
}
