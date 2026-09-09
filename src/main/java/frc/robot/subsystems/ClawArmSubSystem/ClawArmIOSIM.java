package frc.robot.subsystems.ClawArmSubSystem;

import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.sim.TalonFXSimState;

import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.math.system.plant.LinearSystemId;
import edu.wpi.first.wpilibj.RobotController;
import edu.wpi.first.wpilibj.simulation.DCMotorSim;
import frc.robot.subsystems.IntakeSubSystem.INtakeConstants;


public class ClawArmIOSIM extends ClawArmIOCTRE {
    private final TalonFXSimState clawMotorSim;
    private final DCMotorSim clawMotorPhysicsSim;

    public ClawArmIOSIM(){
        super();

        clawMotorSim = clawMotor.getSimState();

        clawMotorPhysicsSim = new DCMotorSim(LinearSystemId.createDCMotorSystem(
            DCMotor.getKrakenX60(1),
            ClawArmConstants.CLAW_MOTOR_SIM_MOI,
            ClawArmConstants.CLAW_MOTOR_GEAR_RATIO),
                DCMotor.getKrakenX60(1));
    }



    public void updateInputs(ClawArmIOInputs inputs){
        updateSimulation();
        super.updateInputs(inputs);
    }


    public void updateSimulation(){
        clawMotorSim.setSupplyVoltage(RobotController.getBatteryVoltage());

        clawMotorPhysicsSim.setInputVoltage(clawMotorSim.getMotorVoltage());

        clawMotorPhysicsSim.update(0.02);

        clawMotorSim.setRawRotorPosition(clawMotorPhysicsSim.getAngularPosition().times(ClawArmConstants.CLAW_MOTOR_GEAR_RATIO));
        clawMotorSim.setRotorVelocity(clawMotorPhysicsSim.getAngularVelocity().times(ClawArmConstants.CLAW_MOTOR_GEAR_RATIO));


    }

}
