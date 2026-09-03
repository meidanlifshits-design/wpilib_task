// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.CommandScheduler;
import frc.robot.subsystems.IntakeSubSystem.Intake.IntakeSystemState;
import frc.robot.subsystems.SuperStructure.SuperState;


public class Robot extends TimedRobot {
  private Command m_autonomousCommand;

  private final RobotContainer m_robotContainer;

  public Robot() {
    m_robotContainer = new RobotContainer();
  }

  @Override
  public void robotPeriodic() {
    CommandScheduler.getInstance().run();
  }

  @Override
  public void disabledInit() {}

  @Override
  public void disabledPeriodic() {}

  @Override
  public void disabledExit() {}

  @Override
  public void autonomousInit() {
    System.out.println("autonomus");
    m_robotContainer.superStructure.setWantedState(SuperState.OPEN);
    //m_robotContainer.intake.setWantedSystemState(IntakeSystemState.OPEN);
    //m_autonomousCommand = m_robotContainer.getAutonomousCommand();
    // m_robotContainer.joystickSim.setRawButton(1, false);
    // m_robotContainer.joystickSim.setRawButton(1, true);
    


    if (m_autonomousCommand != null) {
      //m_autonomousCommand.schedule();
    }
  }

  @Override
  public void autonomousPeriodic() {}

  @Override
  public void autonomousExit() {}

  @Override
  public void teleopInit() {                                                  
      System.out.println("teleop");
      //m_robotContainer.intake.setWantedSystemState(IntakeSystemState.CLOSE);
    if (m_autonomousCommand != null) {
      m_autonomousCommand.cancel();
    }
  }

  @Override
  public void teleopPeriodic() {}

  @Override
  public void teleopExit() {}

  @Override
  public void testInit() {
    CommandScheduler.getInstance().cancelAll();
  }

  @Override
  public void testPeriodic() {}

  @Override
  public void testExit() {}
}
