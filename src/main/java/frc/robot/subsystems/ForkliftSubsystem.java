package frc.robot.subsystems;

import edu.wpi.first.wpilibj.Servo;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class ForkliftSubsystem extends SubsystemBase {

   
     Servo ForkliftServo;

    public ForkliftSubsystem() {

        ForkliftServo = new Servo(Constants.SubsystemConstants.ServoCANID);
    }




        
    public void ForkliftServoPercentSpeed (double speed){
        ForkliftServo.set(speed);
    }

}
