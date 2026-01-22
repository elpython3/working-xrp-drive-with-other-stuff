// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj.xrp.XRPReflectanceSensor;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class LineReader extends SubsystemBase {
  private static XRPReflectanceSensor reader = new XRPReflectanceSensor();
  /** Creates a new LineReader. */
  public LineReader() {
    // reader = new XRPReflectanceSensor();
  }

  public static double getDirection() { // right = true, left = false
    if (reader.getLeftReflectanceValue() - reader.getRightReflectanceValue() < -0.2) {
      return -0.5;
    } else if (reader.getLeftReflectanceValue() - reader.getRightReflectanceValue() > 0.2) {
      return 0.5;
    } else {
      return 0.0;
    }
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}
