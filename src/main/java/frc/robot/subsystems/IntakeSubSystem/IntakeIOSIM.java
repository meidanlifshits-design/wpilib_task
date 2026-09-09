package frc.robot.subsystems.IntakeSubSystem;

import java.lang.annotation.Target;
import java.nio.file.OpenOption;

import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.sim.TalonFXSimState;

import edu.wpi.first.math.system.LinearSystem;
import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.math.system.plant.LinearSystemId;
import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.wpilibj.RobotController;
import edu.wpi.first.wpilibj.motorcontrol.Talon;
import edu.wpi.first.wpilibj.simulation.DCMotorSim;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;

public class IntakeIOSIM extends IntakeIOCTRE{
    private final TalonFXSimState rollerMotorSim;
    private final TalonFXSimState openingMotorSim;

    private final DCMotorSim rollerPhysicsSim;
    private final DCMotorSim openingMotorPhysicsSim;

    public IntakeIOSIM() {
        super();

        rollerMotorSim = roller.getSimState();
        openingMotorSim = openingMotor.getSimState();

        rollerPhysicsSim = new DCMotorSim(LinearSystemId.createDCMotorSystem(
            DCMotor.getKrakenX60(1),
            INtakeConstants.ROLLER_SIM_MOI,
            INtakeConstants.ROLLER_GEAR_RATIO),
                DCMotor.getKrakenX60(1));
        openingMotorPhysicsSim = new DCMotorSim(LinearSystemId.createDCMotorSystem(
            DCMotor.getKrakenX60(1),
            INtakeConstants.OPENING_MOTOR_SIM_MOI,
            INtakeConstants.OPENING_MOTOR_GEAR_RATIO),
                DCMotor.getKrakenX60(1));
        
    }
    @Override
    public void updateInputs(IntakeIOInputs inputs){
        updateSimulation();
        super.updateInputs(inputs);
    }
    public void updateSimulation(){
        rollerMotorSim.setSupplyVoltage(RobotController.getBatteryVoltage());
        openingMotorSim.setSupplyVoltage(RobotController.getBatteryVoltage());

        rollerPhysicsSim.setInputVoltage(rollerMotorSim.getMotorVoltage());
        openingMotorPhysicsSim.setInputVoltage(openingMotorSim.getMotorVoltage());

        rollerPhysicsSim.update(0.02);
        openingMotorPhysicsSim.update(0.02);
        
        rollerMotorSim.setRawRotorPosition(rollerPhysicsSim.getAngularPosition().times(INtakeConstants.ROLLER_GEAR_RATIO));
        openingMotorSim.setRawRotorPosition(openingMotorPhysicsSim.getAngularPosition().times(INtakeConstants.OPENING_MOTOR_GEAR_RATIO));

        rollerMotorSim.setRotorVelocity(
        rollerPhysicsSim.getAngularVelocity().times(INtakeConstants.ROLLER_GEAR_RATIO)
        );
        openingMotorSim.setRotorVelocity(
        openingMotorPhysicsSim.getAngularVelocity().times(INtakeConstants.OPENING_MOTOR_GEAR_RATIO)
        );
        
        
        
        
    }
}
