// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import java.security.Principal;

import com.ctre.phoenix6.configs.MotorOutputConfigs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.FeedbackSensorSourceValue;
import com.ctre.phoenix6.signals.InvertedValue;

import edu.wpi.first.networktables.TableListener;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class FuelSubsystem extends SubsystemBase {
  /** Creates a new FuelSubsysetm. */

  private TalonFX shooterTop = new TalonFX(56);
  private TalonFX shooterBottom = new TalonFX(58);
  private TalonFX intake = new TalonFX(57); //motors yay


  public FuelSubsystem() {
  
     var ShooterTopConfig = new TalonFXConfiguration();
      ShooterTopConfig.MotorOutput.Inverted = InvertedValue.CounterClockwise_Positive;    
  }
  
  public void setIntakePower(double power){
    intake.set(power);
  }

  public void setShooterPower(double power){
    shooterTop.set(power);
    shooterBottom.set(power);
  }
 

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}
