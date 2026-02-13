// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

//package declaration
package frc.robot;
//imports
import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.systems.owbFlywheels.owb;
import frc.robot.systems.owbFlywheels.owbIO;


public class RobotContainer {
  private final CommandXboxController owbcontroller = new CommandXboxController(0);
  private final owb mowb;

  public RobotContainer() {
    mowb = new owb(new owbIO() {
        
    });

    configureBindings();
  }

  private void configureBindings() {
    owbcontroller.x()
    .whileTrue(
      mowb.setMotorCommand()
    );

  }

  public Command getAutonomousCommand() {
    return Commands.print("No autonomous command configured");
  }
}
