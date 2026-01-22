// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj.xrp.XRPRangefinder;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Eyes extends SubsystemBase {
  private XRPRangefinder ultrasonic;
  /** Creates a new Ultrasonic. */
  public Eyes() {
    ultrasonic = new XRPRangefinder();
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run

  }

  public double computeAngle() {
    double angle = 1;
    if (ultrasonic.getDistanceInches() < 5) {
      angle =  (90 -  (ultrasonic.getDistanceInches() * 90 / 5.0));
      // angle = 22.5;
      // System.out.println(ultrasonic.getDistanceInches());
    } else {
      angle = 1;
      // angle = 67.5;
    }
    // System.out.println("Banana");
    return angle;
  }
}
