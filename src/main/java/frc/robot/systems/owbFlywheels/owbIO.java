package frc.robot.systems.owbFlywheels;

/** The owb subsystem's hardware interface. */
public interface owbIO {

  public static class owbIOInputs {

    // Whether the motor is connected and responding
    public boolean iIsowbConnected = false;
    public double iowbVelocityRPS = 0.0;
    public double iowbAccelerationRPSS = 0.0;
    public double iowbMotorVolts = 0.0;
    public double iowbSupplyCurrentAmps = 0.0;
    public double iowbStatorCurrentAmps = 0.0;
    public double iowbTempCelsius = 0.0;
  }

  public default void updateInputs(owbIOInputs inputs) {}

  /**
   * Applies a voltage to the owb motor.
   *
   * @param volts Voltage from -12 to +12
   */
  public default void setVoltage(double volts) {}

  /** Stops the owb motor. For TalonFX, this usually sets the motor to neutral. */
  public default void stop() {}

  public default void setowbPID(int pSlot, double pKP, double pKI, double pKD) {}
}
