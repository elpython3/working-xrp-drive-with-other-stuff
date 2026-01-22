// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj.xrp.XRPServo;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class ServoArm extends SubsystemBase {

  private XRPServo arm;
  /** Creates a new ServoArm. */
  public ServoArm() {
    arm = new XRPServo(4);
    arm.setAngle(5);
  }

  public void rotate(double angle) {
    if (angle > 1 && angle < 90) {
      if (arm.getAngle() < 90 && arm.getAngle() > 1) {
        arm.setAngle(angle);
      }
    }
    System.out.println(arm.getAngle());
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}
