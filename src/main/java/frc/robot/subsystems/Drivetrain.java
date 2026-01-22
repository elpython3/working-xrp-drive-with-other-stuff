// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj.xrp.XRPMotor;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Drivetrain extends SubsystemBase {
  /** Creates a new Drivetrain. */
  private XRPMotor leftMotor;
  private XRPMotor rightMotor;
  public Drivetrain() {
    leftMotor = new XRPMotor(0);
    rightMotor = new XRPMotor(1);
  }

  public void move(double leftStick, double rightStick) {
    double left = leftStick;
    double right = leftStick;

    left -= rightStick;
    right += rightStick;

    leftMotor.set(left);
    rightMotor.set(right);
  }

  public void stop() {
    leftMotor.set(0);
    rightMotor.set(0);
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}
