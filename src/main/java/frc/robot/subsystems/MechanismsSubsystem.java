package frc.robot.subsystems;

import com.ctre.phoenix.motorcontrol.can.TalonSRX;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.BrushedMotorWiringValue;

import edu.wpi.first.wpilibj.Servo;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class MechanismsSubsystem extends SubsystemBase {

     TalonSRX krakenExampleMotor;
     TalonSRX krakenExampleFollower;
     TalonSRX ElevatorMotor;
     Servo ForkliftServo;

    public MechanismsSubsystem() {

        krakenExampleMotor = new TalonFX(Constants.SubsystemConstants.kKrakenExampleCANID);
        krakenExampleFollower = new TalonFX(Constants.SubsystemConstants.kKrakenFollowerExampleCANID);
        ElevatorMotor = new TalonSRX(Constants.SubsystemConstants.ElevatorCANID);
        ForkliftServo = new Servo(Constants.SubsystemConstants.ServoCANID);
    }

     public void SpinMotorPercentSpeed (double speed){
        krakenExampleMotor.set(speed);
    }

    public void ElevatorMotorPercentSpeed (double speed){
        ElevatorMotor.set(speed);
    }
        
    public void ForkliftServoPercentSpeed (double speed){
        ForkliftServo.set(speed);
    }

}
