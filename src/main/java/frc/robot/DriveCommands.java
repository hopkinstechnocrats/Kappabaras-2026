package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.Constants;
import frc.robot.Constants.SubsystemConstants;
import frc.robot.subsystems.DriveSubsystem;

public class DriveCommands extends Command {


     new RunCommand(
                    () -> {
                      DriveSubsystem.drive(Constants.SubsystemConstants.maxMotorOutput*driveController.getLeftY(),
                      Constants.SubsystemConstants.maxMotorOutput*driveController.getRightY());
                    }
            , driveSubsystem);

                  }                  
