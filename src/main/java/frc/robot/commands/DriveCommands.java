 package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.Constants;
import frc.robot.subsystems.DriveSubsystem; //Imports the MotorExamples subystem
public class DriveCommands extends Command {

   
        public static Command Drive (DriveSubsystem driveSubsystem){
            return Commands.run(() -> {
                driveSubsystem.drive(Constants.SubsystemConstants.autoSpeed, Constants.SubsystemConstants.autoSpeed);
            }, driveSubsystem);
        }

    }       

        