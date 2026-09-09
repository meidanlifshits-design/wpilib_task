// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.commands.OpenIntakeWithTimeout;
import frc.robot.subsystems.SuperStructure;
import frc.robot.subsystems.ClawArmSubSystem.ClawArm;
import frc.robot.subsystems.ClawArmSubSystem.ClawArmIOCTRE;
import frc.robot.subsystems.ClawArmSubSystem.ClawArmIOSIM;
import frc.robot.subsystems.IntakeSubSystem.Intake;
import frc.robot.subsystems.IntakeSubSystem.IntakeIO;
import frc.robot.subsystems.IntakeSubSystem.IntakeIOCTRE;
import frc.robot.subsystems.IntakeSubSystem.IntakeIOSIM;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj.Joystick;
import edu.wpi.first.wpilibj.RobotBase;
import edu.wpi.first.wpilibj2.command.button.JoystickButton;
import edu.wpi.first.wpilibj2.command.button.CommandPS5Controller;
public class RobotContainer {
  
 
  
  //CommandPS5Controller joystick = new CommandPS5Controller(Constants.OperatorConstants.kDriverControllerPort);
  //public ClawArm clawarm = new ClawArm();
  //public SnapClaw snapClawCommand = new SnapClaw(clawarm);//
  //Command sequenceTimeoutAndSnap = Commands.sequence(
    //openIntakeCommand
    //snapClawCommand
//);
  private final Intake intake;
  private final ClawArm clawArm;
  public final SuperStructure superStructure;
  
  public RobotContainer() {
    if (RobotBase.isReal()) {
      intake = new Intake(new IntakeIOCTRE());
      clawArm = new ClawArm(new ClawArmIOCTRE());
    } else {
      intake = new Intake(new IntakeIOSIM());
      clawArm = new ClawArm(new ClawArmIOSIM());
    }

    
    superStructure = new SuperStructure(intake, clawArm);
    configureBindings();
  }
      
   
  private void configureBindings() {
    //new JoystickButton(joystick, 1)
      //     .onTrue(openIntakeCommand);
      //joystick.cross().whileTrue(openIntakeCommand);
  }

  //public Command getAutonomousCommand() {
    //return openIntakeCommand;
    
  //}
}