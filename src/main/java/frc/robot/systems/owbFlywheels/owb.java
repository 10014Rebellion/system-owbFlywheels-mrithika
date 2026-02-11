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

    public Command setMotorCommand(double psetPoint){
      return new FunctionalCommand (
        () ->{ //init

        },
        ()->{

          double encoderReading = mowbInputs.iowbVelocityRPS; //getting encoder reading
          double error = Math.abs(encoderReading - psetPoint); //getting encoder reading - setpoint

          if(error < 5) { // We're done! We're at the setpoint!
            setowbVolts(0); // if we are at setpoint then set the voltage to zero
          } // If its less than setpoint, go up!
          else if (encoderReading < psetPoint){ // if we are less than the set point that we make it go up
            setowbVolts(0.15);
          }
          else { // If its more than setopint, go down!
            setowbVolts(-0.15); // if it is more than we make it go dow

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
