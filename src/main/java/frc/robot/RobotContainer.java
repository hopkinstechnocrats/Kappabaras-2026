// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;


import edu.wpi.first.wpilibj.GenericHID;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.RunCommand;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.subsystems.DriveSubsystem;
import frc.robot.subsystems.ForkliftSubsystem;
import frc.robot.subsystems.ElevatorSubsystem;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.commands.ForkliftCommands;
import frc.robot.commands.ElevatorCommands;
import frc.robot.commands.DriveCommands;

/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and button mappings) should be declared here.
 */
public class RobotContainer {
  // The robot's subsystems and commands are defined here...
  private final DriveSubsystem driveSubsystem = new DriveSubsystem();

  private final ForkliftSubsystem ForkliftSubsystem = new ForkliftSubsystem();
  private final ElevatorSubsystem ElevatorSubsystem = new ElevatorSubsystem();

  private final XboxController driveController = new XboxController(Constants.SubsystemConstants.driverXboxControllerPort);
  
  private final CommandXboxController operatorController = new CommandXboxController(Constants.SubsystemConstants.operatorXboxControllerPort);

  /** The container for the robot. Contains subsystems, OI devices, and commands. */
  public RobotContainer() {
    ForkliftSubsystem.setDefaultCommand(ForkliftCommands.ForkliftStopCommand(ForkliftSubsystem));
    ElevatorSubsystem.setDefaultCommand(ElevatorCommands.ElevatorStopCommand(ElevatorSubsystem));
    // Configure the button bindings
    configureButtonBindings();
    driveSubsystem.setDefaultCommand(
            new RunCommand(
                    () -> {
                      driveSubsystem.drive(Constants.SubsystemConstants.maxMotorOutput*driveController.getLeftY(),
                      Constants.SubsystemConstants.maxMotorOutput*driveController.getRightY());
                    }
            , driveSubsystem)
    );
  
    
  }

  /**
   * Use this method to define your button->command mappings. Buttons can be created by
   * instantiating a {@link GenericHID} or one of its subclasses ({@link
   * edu.wpi.first.wpilibj.Joystick} or {@link XboxController}), and then passing it to a {@link
   * edu.wpi.first.wpilibj2.command.button.JoystickButton}.
   */
  private void configureButtonBindings() {

    operatorController.a().whileTrue(ElevatorCommands.ElevatorSpinCommand(ElevatorSubsystem));
    operatorController.b().whileTrue(ForkliftCommands.ForkliftSpinCommand(ForkliftSubsystem));
    operatorController.x().whileTrue(ElevatorCommands.ElevatorBackSpinCommand(ElevatorSubsystem));
    operatorController.y().whileTrue(ForkliftCommands.ForkliftBackSpinCommand(ForkliftSubsystem));
    // driveController.leftTrigger().whileTrue(DriveCommands.Drive(
    //             driveSubsystem,
    //             Constants.SubsystemConstants.maxMotorOutputTurbo*driveController.getLeftY(),
    //             Constants.SubsystemConstants.maxMotorOutputTurbo*driveController.getRightY()
    //             ));
  }
   

  public DriveSubsystem getDriveSubsystem() {
    return driveSubsystem;
  }
  
  
  /**
   * Use this to pass the autonomous command to the main {@link Robot} class.
   *
   * @return the command to run in autonomous
   */ 
  public Command getAutonomousCommand() {
    return new SequentialCommandGroup(
      DriveCommands.Drive(driveSubsystem, -.6, -.6).withTimeout(2.5));
    // An ExampleCommand will run in autonomous
  }
}