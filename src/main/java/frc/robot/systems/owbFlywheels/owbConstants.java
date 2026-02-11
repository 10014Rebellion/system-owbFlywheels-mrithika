package frc.robot.systems.owbFlywheels;

import com.ctre.phoenix6.signals.NeutralModeValue;

public class owbConstants {

  // flywheel motor CAN ID
  public static final int kowbMotorID = 15; // TODO: TUNE ME

  // flywheels should coast when stopped
  // public static final NeutralMode kNeutralMode = NeutralMode.Coast;
  public static final NeutralModeValue kNeutralMode = NeutralModeValue.Coast;

  // max RPM of the flywheel
  public static final double kMaxRPM = 5000; // TODO: TUNE ME

  // current limit to protect motor
  public static final int kCurrentLimit = 60;
}
