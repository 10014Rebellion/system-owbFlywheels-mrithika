package frc.robot.systems.owbFlywheels;


import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.FunctionalCommand;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.systems.owbFlywheels.owbIO.owbIOInputs;

public class owb extends SubsystemBase {
  private final owbIO mowbIO;
  private final owbIOInputs mowbInputs = new owbIOInputs();

  public owb(owbIO powbIO) {
    mowbIO = powbIO;
  }

    public void setowbVolts(double pVolts) {
      mowbIO.setVoltage(pVolts);
    }

    public void stopowbMotor() {
      mowbIO.stop();
    }

    public void setMotorPosition(double meters){

    }

    public void getMotorEconderDeg(){

    }

    public void setowbMotorPID(int pSlot, double pKP, double pKI, double pKD){
      mowbIO.setowbPID(pSlot, pKP, pKI, pKD);
    }

    public Command setMotorCommand(){
      return new FunctionalCommand (
        () ->{ //init

        },
        ()->{

          double encoderReading = mowbInputs.iowbVelocityRPS; //getting encoder reading
          double minRPS = 10;
          double maxRPS = 100;
          if(encoderReading < minRPS){
            setowbVolts(maxRPS);
          }

        },
        (interrupted) -> {//end
          setowbVolts(0);
        },
        ()->false,
        this
      );

    }

    @Override
    public void periodic() {
      mowbIO.updateInputs(mowbInputs);
    }



}
