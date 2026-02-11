// REBELLION 10014

package frc.robot.systems.owbFlywheels;

import com.ctre.phoenix6.BaseStatusSignal;
import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.configs.SlotConfigs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.FeedbackSensorSourceValue;
import edu.wpi.first.units.measure.AngularAcceleration;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;
import edu.wpi.first.units.measure.Temperature;
import edu.wpi.first.units.measure.Voltage;
import frc.lib.hardware.HardwareRecords.BasicMotorHardware;

public class owbIOKrakenx44 implements owbIO {
  private final TalonFX mowbMotor;
  private final VoltageOut mowbVoltageControl = new VoltageOut(0.0);

  private final StatusSignal<AngularVelocity> mowbVelocityRPS;
  private final StatusSignal<Voltage> mowbVoltage;
  private final StatusSignal<Current> mowbSupplyCurrent;
  private final StatusSignal<Current> mowbStatorCurrent;
  private final StatusSignal<Temperature> mowbTempCelsius;
  private final StatusSignal<AngularAcceleration> mowbAccelerationRPSS;

  public owbIOKrakenx44(BasicMotorHardware pMotorHardware) {
    this.mowbMotor = new TalonFX(pMotorHardware.motorID(), pMotorHardware.canBus());
    var owbConfig = new TalonFXConfiguration();

    owbConfig.CurrentLimits.SupplyCurrentLimitEnable = true;
    owbConfig.CurrentLimits.SupplyCurrentLimit = pMotorHardware.currentLimit().supplyCurrentLimit();
    owbConfig.CurrentLimits.StatorCurrentLimitEnable = true;
    owbConfig.CurrentLimits.StatorCurrentLimit = pMotorHardware.currentLimit().statorCurrentLimit();

    owbConfig.Voltage.PeakForwardVoltage = 12;
    owbConfig.Voltage.PeakReverseVoltage = -12;

    owbConfig.MotorOutput.NeutralMode = pMotorHardware.neutralMode();
    owbConfig.MotorOutput.Inverted = pMotorHardware.direction();

    owbConfig.Feedback.FeedbackSensorSource = FeedbackSensorSourceValue.RotorSensor;
    owbConfig.Feedback.SensorToMechanismRatio = pMotorHardware.rotorToMechanismRatio();

    mowbVelocityRPS = mowbMotor.getVelocity();
    mowbAccelerationRPSS = mowbMotor.getAcceleration();
    mowbVoltage = mowbMotor.getMotorVoltage();
    mowbSupplyCurrent = mowbMotor.getSupplyCurrent();
    mowbStatorCurrent = mowbMotor.getStatorCurrent();
    mowbTempCelsius = mowbMotor.getDeviceTemp();

    mowbMotor.getConfigurator().apply(owbConfig);
  }

  @Override
  public void updateInputs(owbIOInputs pInputs) {
    pInputs.iIsowbConnected =
        BaseStatusSignal.refreshAll(
                mowbVelocityRPS,
                mowbAccelerationRPSS,
                mowbVoltage,
                mowbSupplyCurrent,
                mowbStatorCurrent,
                mowbTempCelsius)
            .isOK();
    pInputs.iowbVelocityRPS = mowbVelocityRPS.getValueAsDouble();
    pInputs.iowbAccelerationRPSS = mowbAccelerationRPSS.getValueAsDouble();
    pInputs.iowbMotorVolts = mowbVoltage.getValueAsDouble();
    pInputs.iowbSupplyCurrentAmps = mowbSupplyCurrent.getValueAsDouble();
    pInputs.iowbStatorCurrentAmps = mowbStatorCurrent.getValueAsDouble();
    pInputs.iowbTempCelsius = mowbTempCelsius.getValueAsDouble();
  }

  @Override
  public void setVoltage(double pVolts) {
    mowbMotor.setControl(mowbVoltageControl.withOutput(pVolts));
  }

  @Override
  public void stop() {
    mowbMotor.stopMotor();
  }

  @Override
  public void setowbPID(int pSlot, double pKP, double pKI, double pKD) {
    var slotConfig = new SlotConfigs();
    slotConfig.SlotNumber = pSlot;
    slotConfig.kP = pKP;
    slotConfig.kI = pKI;
    slotConfig.kD = pKD;
  }
}
