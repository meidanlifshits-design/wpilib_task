package frc.robot.subsystems.IntakeSubSystem;

import java.lang.reflect.Array;
import java.util.ArrayList;
import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.units.measure.Angle;
import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.BaseStatusSignal;
import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.GravityTypeValue;
import com.ctre.phoenix6.signals.NeutralModeValue;
import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularAcceleration;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;
import edu.wpi.first.units.measure.Temperature;
import edu.wpi.first.units.measure.Voltage;

public class IntakeIOCTRE implements IntakeIO{
    protected final TalonFX roller;
    protected final TalonFX openingMotor;
    private BaseStatusSignal rollerPositionSignal;
    private BaseStatusSignal rollerVelocitySignal;
    private BaseStatusSignal rollerVolatageSignal;
    private BaseStatusSignal rollerStatorCurrentSignal;
    private BaseStatusSignal rollerSupplyCurrentSignal;
    private BaseStatusSignal rollerTemperatureSignal;
    private BaseStatusSignal rollerIsConnectedSignal;
    
    private BaseStatusSignal openingMotorPositionSignal;
    private BaseStatusSignal openingMotorVelocitySignal;
    private BaseStatusSignal openingMotorVolatageSignal;
    private BaseStatusSignal openingMotorStatorCurrentSignal;
    private BaseStatusSignal openingMotorSupplyCurrentSignal;
    private BaseStatusSignal openingMotorTemperatureSignal;
    private BaseStatusSignal openingMotorIsConnected;
    private BaseStatusSignal[] signals;
    public IntakeIOCTRE(){
        roller = new TalonFX(0);
        openingMotor = new TalonFX(1);

        rollerPositionSignal = roller.getPosition();
        rollerVelocitySignal = roller.getVelocity();
        rollerVolatageSignal = roller.getMotorVoltage();
        rollerStatorCurrentSignal = roller.getStatorCurrent();
        rollerSupplyCurrentSignal = roller.getSupplyCurrent();
        rollerTemperatureSignal = roller.getDeviceTemp();
        
        openingMotorPositionSignal = openingMotor.getPosition();    
        openingMotorVelocitySignal = openingMotor.getVelocity();
        openingMotorVolatageSignal = openingMotor.getMotorVoltage();
        openingMotorStatorCurrentSignal = openingMotor.getStatorCurrent();
        openingMotorSupplyCurrentSignal = openingMotor.getSupplyCurrent();
        openingMotorTemperatureSignal = openingMotor.getDeviceTemp();

        signals = new BaseStatusSignal[] {
            rollerPositionSignal,
            rollerVelocitySignal,
            rollerVolatageSignal,
            rollerStatorCurrentSignal,
            rollerSupplyCurrentSignal,
            rollerTemperatureSignal,
            openingMotorPositionSignal,
            openingMotorVelocitySignal,
            openingMotorVolatageSignal,
            openingMotorStatorCurrentSignal,
            openingMotorSupplyCurrentSignal,
            openingMotorTemperatureSignal
        };

    }
    @Override
    public void setRollerSpeed(double speed){
        roller.set(speed);
    }
    @Override
    public void setOpeningMotorSpeed(double speed){
        openingMotor.set(speed);
    }
    @Override
    public void updateInputs(IntakeIOInputs inputs){
        BaseStatusSignal.refreshAll(signals);
        inputs.rollerPosition = rollerPositionSignal.getValueAsDouble();
        inputs.rollerVelocity = rollerVelocitySignal.getValueAsDouble();
        inputs.rollerVoltage = rollerVolatageSignal.getValueAsDouble();
        inputs.rollerStatorCurrent = rollerStatorCurrentSignal.getValueAsDouble();
        inputs.rollerSupplyCurrent = rollerSupplyCurrentSignal.getValueAsDouble();
        inputs.rollerTemperature = rollerTemperatureSignal.getValueAsDouble();
        inputs.rollerIsConnected = roller.isConnected();
        inputs.openingMotorPosition = openingMotorPositionSignal.getValueAsDouble();
        inputs.openingMotorVelocity = openingMotorVelocitySignal.getValueAsDouble();
        inputs.openingMotorVoltage = openingMotorVolatageSignal.getValueAsDouble();
        inputs.openingMotorStatorCurrent = openingMotorStatorCurrentSignal.getValueAsDouble();
        inputs.openingMotorSupplyCurrent = openingMotorSupplyCurrentSignal.getValueAsDouble();
        inputs.openingMotorTemperature = openingMotorTemperatureSignal.getValueAsDouble();
        inputs.openingMotorIsConnected = openingMotor.isConnected();
        
    }



     
    
    
}
