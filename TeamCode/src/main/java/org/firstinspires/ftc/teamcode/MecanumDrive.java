package org.firstinspires.ftc.teamcode;

import static org.firstinspires.ftc.teamcode.pedroPathing.Tuning.follower;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.pedropathing.geometry.Pose;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.hardware.camera.BuiltinCameraDirection;
import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagPoseFtc;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;

import java.util.List;

// IMPORTANT LINKS AND SHISH
// PANELS: 192.168.43.1:8001

public class MecanumDrive {
    private HardwareMap hardwareMap;

    public final DcMotorEx leftFront, leftBack, rightBack, rightFront;

    public MecanumDrive(HardwareMap hardwareMapRef) {
        hardwareMap = hardwareMapRef;

        leftFront = hardwareMap.get(DcMotorEx.class, "fl");
        rightFront = hardwareMap.get(DcMotorEx.class, "fr");
        leftBack = hardwareMap.get(DcMotorEx.class, "bl");
        rightBack = hardwareMap.get(DcMotorEx.class, "br");


        leftFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        leftBack.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightBack.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        leftFront.setDirection(DcMotorSimple.Direction.REVERSE);
        leftBack.setDirection(DcMotorSimple.Direction.REVERSE);
    }




    public void runDriveCode(float left_stick_x, float left_stick_y, float right_stick_x) {



        // May need to mess with signs
        double strafe = left_stick_x;
        double drive = left_stick_y;
        double turn = right_stick_x;


        double frontLeftPower = drive - turn - strafe;
        double frontRightPower = drive + turn + strafe;
        double backLeftPower = drive - turn + strafe;
        double backRightPower = drive + turn - strafe;

        // Send calculated power to wheels
        leftFront.setPower(frontLeftPower);
        rightFront.setPower(frontRightPower);
        leftBack.setPower(backLeftPower);
        rightBack.setPower(backRightPower);

    }

}

class StateMachine {
    private HardwareMap hardwareMap;
    IOManager ioManager;
    boolean isRedAlliance = true;
    boolean isWallSide = true;
    private final Pose startPoseRedGoal = new Pose(118.638, 129.298, Math.toRadians(216));
    private final Pose startPoseBlueWall = new Pose(56, 8, Math.toRadians(90));
    private final Pose startPoseBlueGoal = new Pose(25.671, 129.795, Math.toRadians(-36));
    private final Pose startPoseRedWall = new Pose(88, 8, Math.toRadians(90));
    public Pose startPose = startPoseRedWall;
    double targetWorldAngle;

    // Initialization
    public StateMachine(HardwareMap hardwareMap_Ref) {
        hardwareMap = hardwareMap_Ref;

        ioManager = new IOManager(hardwareMap);
    }
    public void runStateInit(boolean teamSet, boolean toggleRedAlliance, boolean toggleWallSide) {
        if (!teamSet) {
            if (toggleRedAlliance) {
                isRedAlliance = !isRedAlliance;

            }
            if (toggleWallSide) {
                isWallSide = !isWallSide;
            } else {
                if (isRedAlliance) {
                    targetWorldAngle = 45;
                    if (isWallSide) {
                        startPose = startPoseRedWall;
                    } else {
                        startPose = startPoseRedGoal;
                    }
                } else {
                    targetWorldAngle = 135;
                    if (isWallSide) {
                        startPose = startPoseBlueWall;
                    } else {
                        startPose = startPoseBlueGoal;
                    }
                }
            }
        }

        // follower.setStartingPose(startPose);
    }


    // Get manager-class functions
    public IOManager getIoManager() { return ioManager; }




    public void runFunctions(boolean toggleIntakeButton, boolean ShooterButton, float servoPositionMax,float servoPositionMin, float rotatinatorSpeed, float outtakeTargetSpeed) {
        ioManager.runIntake(toggleIntakeButton, outtakeTargetSpeed);
        ioManager.runOuttake(ShooterButton, outtakeTargetSpeed);
        ioManager.runStopper(servoPositionMax, servoPositionMin, ShooterButton);
        ioManager.runManualRotatinator(rotatinatorSpeed);
        //ioManager.runAutoRotatinator(targetWorldAngle, follower.getHeading());
    }


}

class IOManager {

    public final DcMotorEx outtakeMotor, rotaterMotor, intakeMotor, rotatanaitorMotor;
    public final Servo stopperServo;
    private HardwareMap hardwareMap;

    boolean isOuttakeActive = false;
    boolean isStopperActive = false;

    private static final boolean USE_WEBCAM = true;  // true for webcam, false for phone camera
    private AprilTagProcessor aprilTag;
    private VisionPortal visionPortal;
    AprilTagPoseFtc cam_pose = null;
    boolean isIntakeActive = false;
    double rotatanaitorTarget = 0;
    // Initialization
    public IOManager(HardwareMap hardwareMap_Ref) {
        hardwareMap = hardwareMap_Ref;

        outtakeMotor = hardwareMap.get(DcMotorEx.class, "out");
        outtakeMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rotaterMotor = hardwareMap.get(DcMotorEx.class, "rot");
        rotaterMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        outtakeMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        outtakeMotor.setDirection(DcMotorEx.Direction.FORWARD);
        rotaterMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rotaterMotor.setDirection(DcMotorEx.Direction.FORWARD);

        intakeMotor = hardwareMap.get(DcMotorEx.class, "int");
        intakeMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        intakeMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        intakeMotor.setDirection(DcMotorEx.Direction.FORWARD);

        rotatanaitorMotor = hardwareMap.get(DcMotorEx.class, "rot");
        rotatanaitorMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        rotatanaitorMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rotatanaitorMotor.setDirection(DcMotorSimple.Direction.FORWARD);

        stopperServo = hardwareMap.get(Servo. class, "stp");

      //  initAprilTag();
    }
    public void runAutoRotatinator(double rotatanaitorTarget, double robotAngle) {
        //rotatanaitorTarget - robotangle - rotatanaitorCurrentAngle;


    }
    public void runIntake(boolean toggleIntakeButton, float outtakeTargetSpeed) {
        if (toggleIntakeButton) {
            isIntakeActive = !isIntakeActive;
        }

        if (isIntakeActive && !isStopperActive|| !(outtakeMotor.getVelocity() > -(outtakeTargetSpeed)+50)){
            intakeMotor.setPower(1);
        } else {
            intakeMotor.setPower(0);
        }
    }

    public void runOuttake(boolean ShooterButton, float outtakeTargetSpeed) {

        if (isStopperActive) {
            outtakeMotor.setVelocity(-outtakeTargetSpeed);
        } else {
            outtakeMotor.setVelocity(0);
        }
    }


    public void runStopper(float servoPositionMax, float servoPositionMin, boolean ToggleStopperButton) {
        if (ToggleStopperButton) {
            isStopperActive = !isStopperActive;
        }
        if (isStopperActive) {
            stopperServo.setPosition(servoPositionMax);
        } else {
            stopperServo.setPosition(servoPositionMin);
        }

    }

    public void runManualRotatinator(float rotatatinatorSpeed) {
        rotatanaitorTarget += (rotatatinatorSpeed * 0.4);
    }







    private void initAprilTag() {

        // Create the AprilTag processor the easy way.
        aprilTag = AprilTagProcessor.easyCreateWithDefaults();

        // Create the vision portal the easy way.
        if (USE_WEBCAM) {
            visionPortal = VisionPortal.easyCreateWithDefaults(
                    hardwareMap.get(WebcamName.class, "Webcam 1"), aprilTag);
        } else {
            visionPortal = VisionPortal.easyCreateWithDefaults(
                    BuiltinCameraDirection.BACK, aprilTag);
        }

    }   // end method initAprilTag()

    /*private void telemetryAprilTag() {

        List<AprilTagDetection> currentDetections = aprilTag.getDetections();
        telemetry.addData("# AprilTags Detected", currentDetections.size());

        // Step through the list of detections and display info for each one.
        for (AprilTagDetection detection : currentDetections) {
            //if (detection.metadata != null) {
            telemetry.addLine(String.format("\n==== (ID %d) %s", detection.id, detection.metadata.name));
            //telemetry.addLine(String.format("XYZ %6.1f %6.1f %6.1f  (inch)", detection.ftcPose.x, detection.ftcPose.y, detection.ftcPose.z));
            //telemetry.addLine(String.format("PRY %6.1f %6.1f %6.1f  (deg)", detection.ftcPose.pitch, detection.ftcPose.roll, detection.ftcPose.yaw));
            telemetry.addLine(String.format("RBE %6.1f %6.1f %6.1f  (inch, deg, deg)", detection.ftcPose.range, detection.ftcPose.bearing, detection.ftcPose.elevation));
            //} else {
            telemetry.addLine(String.format("\n==== (ID %d) Unknown", detection.id));
            telemetry.addLine(String.format("Center %6.0f %6.0f   (pixels)", detection.center.x, detection.center.y));
        }

        //telemetry.addLine("\nkey:\nXYZ = X (Right), Y (Forward), Z (Up) dist.");
        //telemetry.addLine("PRY = Pitch, Roll & Yaw (XYZ Rotation)");
        telemetry.addLine("RBE = Range, Bearing & Elevation");

    }*/





} // End of TurretManager class