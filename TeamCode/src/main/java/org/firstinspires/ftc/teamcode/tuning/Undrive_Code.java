//package org.firstinspires.ftc.teamcode.tuning;
//
//import com.acmerobotics.dashboard.FtcDashboard;
//import com.acmerobotics.dashboard.config.Config;
//import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
//import com.acmerobotics.roadrunner.Pose2d;
//import com.acmerobotics.roadrunner.PoseVelocity2d;
//import com.acmerobotics.roadrunner.Vector2d;
//import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//import com.qualcomm.robotcore.hardware.DcMotor;
//
//import org.firstinspires.ftc.teamcode.MecanumDrive;
//
//@TeleOp(name = "Undrive Code", group = "Linear OpMode")
//@Config
//public class Undrive_Code extends LinearOpMode {
//    public int slow = 1;
//    public int slowPiv = 1;
//    public boolean canExtend = false;
//    public boolean isAlreadyPressingLeftBumper = false;
//    public boolean timeTicking = false;
//    public int timer = 1;
//
//    @Override
//    public void runOpMode() throws InterruptedException {
//        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
//
//        //       if (TuningOpModes.DRIVE_CLASS.equals(MecanumDrive.class)) {
//        MecanumDrive drive = new MecanumDrive(hardwareMap, new Pose2d(0, 0, 0));
//
//
////        drive.slideRight.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
////        drive.slideLeft.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
////        drive.slideRight.setTargetPosition(0);
////        drive.slideLeft.setTargetPosition(0);
////        drive.slideRight.setMode(DcMotor.RunMode.RUN_TO_POSITION);
////        drive.slideLeft.setMode(DcMotor.RunMode.RUN_TO_POSITION);
////        drive.slideRight.setPower(1);
////        drive.slideLeft.setPower(1);
//        waitForStart();
//
//        while (opModeIsActive() && !isStopRequested()) {
//            if (gamepad1.b){
//                drive.setDrivePowers(new PoseVelocity2d(
//                        new Vector2d(
//                                -0 / slow,+
//                                0 / slow
//                        ),
//                        (0 / slow) * .75
//                ));
//            }
//            else {
//                drive.setDrivePowers(new PoseVelocity2d(
//                        new Vector2d(
//                                0 / slow, +
//                                0 / slow
//                        ),
//                        (0 / slow) * .75
//                ));
//            }
//
//            drive.updatePoseEstimate();
////          If player 2 is pressing y while player 1 is opening or closing the claw, retract the arm.
////            if (gamepad2.x && !drive.isAlreadyChangingClaw && gamepad1.right_bumper) {
////                timer += 25;
////                timeTicking = true;
////            }
//            if (timeTicking) {
//                timer--;
//            }
//            if (timer == 0) {
//                drive.targetArmExt_Tick = drive.armMin_Ticks;
//                drive.armExtServo.setPosition(drive.targetArmExt_Tick);
//                timer ++;
//                timeTicking = false;
//            }
//
//            if (gamepad1.left_bumper && !isAlreadyPressingLeftBumper) {
//                if (slow == 1) {
//                    slow = 2;
//                } else {
//                    slow = 1;
//                }
//            }
//
//            if(gamepad2.right_stick_button){
//                drive.slideHeight=drive.slideHeights[3];
//                drive.targetArmExt_Tick =drive.scorePosArm;
//            }
//
//            isAlreadyPressingLeftBumper = gamepad1.left_bumper;
//            drive.runClaw(gamepad1.right_bumper);
//            drive.runSlides(gamepad2.right_bumper, gamepad2.left_bumper);
//            drive.setSpeedPivot(gamepad2.b);
//            drive.runArmPos(gamepad2.dpad_down, gamepad2.dpad_up);
//            if(gamepad2.right_trigger+gamepad2.left_trigger>0){
//                canExtend=true;
//            }
//            if(canExtend) {
//                drive.targetArmExt_Tick =drive.armExtServo.getPosition();
//                drive.runArmExt(gamepad2.left_trigger > 0, gamepad2.right_trigger > 0, false);
//            }
//            if (gamepad2.a || gamepad2.y) {
//                drive.slidesAnalog(gamepad2.y, gamepad2.a);
//            }
////
////            telemetry.addData("Changing Claw: ", drive.isAlreadyChangingClaw);
////            telemetry.addData("Timer: " , timer);
////            telemetry.addData("Arm Position: " , drive.armExt.getPosition());
////            telemetry.addData("Arm Target Position: ", drive.armExtension);
////            telemetry.addData("Slide Height Level: " , drive.slideHeight);
////            telemetry.addData("Left Slide Position: " , drive.slideLeft.getCurrentPosition());
////            telemetry.addData("Right Slide Position: " , drive.slideRight.getCurrentPosition());
////
////            telemetry.addData("Left Slide Target Position: " , drive.slideLeft.getTargetPosition());
////            telemetry.addData("Right SlideTarget Position: " , drive.slideRight.getTargetPosition());
//
//
////            telemetry.update();
////            telemetry.addData("y", drive.pose.position.y-63);
////            telemetry.addData("x", drive.pose.position.x-14);
////
//////          telemetry.addData("heading (deg)", Math.toDegrees(drive.pose.heading.toDouble()));
////            telemetry.update();
////
////            TelemetryPacket packet = new TelemetryPacket();
////            packet.fieldOverlay().setStroke("#3F51B5");
////            Drawing.drawRobot(packet.fieldOverlay(), drive.pose);
////            FtcDashboard.getInstance().sendTelemetryPacket(packet);
//        }
//        drive.rightBack.setPower(0);
//        drive.rightFront.setPower(0);
//        drive.leftFront.setPower(0);
//        drive.leftBack.setPower(0);
//
//    }
//}