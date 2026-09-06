package frc.robot.commands;


import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.IntakeSubSystem.Intake;
import frc.robot.subsystems.IntakeSubSystem.Intake.IntakeSystemState;
import edu.wpi.first.wpilibj.Timer;

public class OpenIntakeWithTimeout extends Command {
    private final Timer m_timer = new Timer();
    boolean isItClose = false;
    private final double duration;
    private final Intake intke;
    public OpenIntakeWithTimeout(double duration, Intake intke) {
      this.duration = duration;
      this.intke = intke;
      addRequirements(intke);
    }

    @Override
    public void initialize() {
      intke.setWantedSystemState(IntakeSystemState.OPEN);
      m_timer.reset();
      m_timer.start();
    }
    @Override
    public void execute() {
      if (m_timer.get()>=duration){                    
        intke.setWantedSystemState(IntakeSystemState.CLOSE);
        isItClose = true;
      }
    }
    @Override
    public void end(boolean inturrupted){
      intke.setWantedSystemState(IntakeSystemState.CLOSE);

    }
    @Override
    public boolean isFinished(){
      return isItClose;

    }
}
