package frc.robot.subsystems;

import com.ctre.phoenix.motorcontrol.can.WPI_TalonSRX;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class ForkliftSubsystem extends SubsystemBase {

   
     WPI_TalonSRX ForkliftMotor;

    public ForkliftSubsystem() {

        ForkliftMotor = new WPI_TalonSRX(Constants.SubsystemConstants.ForkliftCANID);
    }
        
    public void ForkliftMotorPercentSpeed (double speed){
        ForkliftMotor.set(speed);
    }

}
