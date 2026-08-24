package frc.robot.commands;


import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Intake;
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
      intke.open();
      m_timer.reset();
      m_timer.start();
    }
    @Override
    public void execute() {
      if (m_timer.get()>=duration){                    
        intke.close();
        isItClose = true;
      }
    }
    @Override
    public void end(boolean inturrupted){
      intke.close();

    }
    @Override
    public boolean isFinished(){
      return isItClose;

    }
}
