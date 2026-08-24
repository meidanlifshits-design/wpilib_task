// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.commands.OpenIntakeWithTimeout;
import frc.robot.subsystems.Intake;



public class RobotContainer {
  public Intake intake = new Intake();
  public OpenIntakeWithTimeout openIntakeCommand = new OpenIntakeWithTimeout(4, intake);


  public RobotContainer() {
    configureBindings();
  }

  private void configureBindings() {}

  public Command getAutonomousCommand() {
    return openIntakeCommand;
  }
}
