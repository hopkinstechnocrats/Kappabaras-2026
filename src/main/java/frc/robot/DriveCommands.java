package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.Constants;

public class DriveCommands extends Command { 

     new RunCommand(
                    () -> {
                      driveSubsystem.drive(Constants.maxMotorOutput*driveController.getLeftY(),
                      Constants.maxMotorOutput*driveController.getRightY());
                    }
            , driveSubsystem)

}
