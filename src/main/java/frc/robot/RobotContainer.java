// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.commands.OpenIntakeWithTimeout;
import frc.robot.commands.SnapClaw;
import frc.robot.subsystems.ClawArm;
import frc.robot.subsystems.Intake;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj.Joystick;
import edu.wpi.first.wpilibj2.command.button.JoystickButton;
import edu.wpi.first.wpilibj2.command.button.CommandPS5Controller;
public class RobotContainer {
  public Intake intake = new Intake();
  public OpenIntakeWithTimeout openIntakeCommand = new OpenIntakeWithTimeout(4, intake);
  CommandPS5Controller joystick = new CommandPS5Controller(Constants.OperatorConstants.kDriverControllerPort);
  //public ClawArm clawarm = new ClawArm();
  //public SnapClaw snapClawCommand = new SnapClaw(clawarm);//
  //Command sequenceTimeoutAndSnap = Commands.sequence(
    //openIntakeCommand
    //snapClawCommand
//);

  
  public RobotContainer() {
    configureBindings();
  }
      
   
  private void configureBindings() {
    //new JoystickButton(joystick, 1)
      //     .onTrue(openIntakeCommand);
      joystick.cross().whileTrue(openIntakeCommand);
  }

  public Command getAutonomousCommand() {
    return openIntakeCommand;
    
  }
}//warning at edu.wpi.first.wpilibj.DriverStation.reportJoystickUnpluggedWarning(DriverStation.java:1345):
// Joystick Button 1 on port 0 not available, check if controller is plugged in
