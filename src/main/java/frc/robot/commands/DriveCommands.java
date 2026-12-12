 package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.subsystems.DriveSubsystem; //Imports the MotorExamples subystem
public class DriveCommands extends Command {

   
        public static Command Drive (DriveSubsystem motorSubsystem, double left, double right){
            return Commands.run(() -> {
                motorSubsystem.drive(left, right);
            }, motorSubsystem);
        }

    }       

        