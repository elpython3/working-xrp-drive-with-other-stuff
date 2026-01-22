// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import edu.wpi.first.wpilibj.xrp.XRPRangefinder;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Eyes;
import frc.robot.subsystems.ServoArm;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class MoveArm extends Command {
  
  Eyes eyeInst;
  ServoArm armInst;
  /** Creates a new MoveArm. */
  public MoveArm(Eyes eyeInst, ServoArm armInst) {
    // Use addRequirements() here to declare subsystem dependencies.
    this.eyeInst = eyeInst;
    this.armInst = armInst;
    addRequirements(eyeInst, armInst);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {}

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    armInst.rotate(eyeInst.computeAngle());
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {}

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }
}
