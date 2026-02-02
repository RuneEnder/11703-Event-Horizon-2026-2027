//package com.example.meepmeeptesting;
//
//import com.acmerobotics.roadrunner.geometry.Pose2d;
//import com.acmerobotics.roadrunner.geometry.Vector2d;
//
//import org.rowlandhall.meepmeep.MeepMeep;
//import org.rowlandhall.meepmeep.roadrunner.DefaultBotBuilder;
//import org.rowlandhall.meepmeep.roadrunner.entity.RoadRunnerBotEntity;
//
//public class MeepMeepTesting {
//    public static Vector2d hangingPos = new Vector2d(0, -33);
//    public static Vector2d backAwayPos1 = new Vector2d(-30, -33);
//    public static Pose2d scorePos = new Pose2d(-55, -55, Math.toRadians(45));
//    public static Pose2d backAwayPos2 = new Pose2d(-34, -35, Math.toRadians(180));
//    public static Pose2d sample1Pos = new Pose2d(-47, -38, Math.toRadians(90));
//    public static Pose2d sample2Pos = new Pose2d(-58, -38, Math.toRadians(90));
//    public static Pose2d sample3Pos = new Pose2d(-56, -24, Math.toRadians(180));
//
//    public static Pose2d sample1PosColor = new Pose2d(36, -24, 0);
//    public static Pose2d sample2PosColor = new Pose2d(47, -24, 0);
//    public static Pose2d sample3PosColor = new Pose2d(56, -24, 0);
//    public static Pose2d backAwayPos2Color = new Pose2d(34,-39,0);
//    public static Pose2d backAwayPos1Color = new Pose2d(32, -37, 0);
//    public static void main(String[] args) {
//        MeepMeep meepMeep = new MeepMeep(600);
//
//        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep).setDimensions(16.25,18)
//                // Set bot constraints: maxVel, maxAccel, maxAngVel, maxAngAccel, track width
//                .setConstraints(60, 60, Math.toRadians(180), Math.toRadians(180), 15)
//                .followTrajectorySequence(drive -> drive.trajectorySequenceBuilder(new Pose2d(-12, -60.4, Math.toRadians(180)))
////                        .lineToLinearHeading(new Pose2d(-56.5, -48.5, Math.toRadians(250)))
////                        .turn(Math.toRadians(-173)) //Turns to 73
////                        .turn(Math.toRadians(173)) //Turns back to 250
////                        .turn(Math.toRadians(-160)) //Turns to 90
////                        .turn(Math.toRadians(160)) //Turns back to 250
////                        .turn(Math.toRadians(-143)) //Turns to 117
////                        .turn(Math.toRadians(143)) //Turns back to 250
//                        .lineToSplineHeading(new Pose2d(0,0,0))
//                        .splineToConstantHeading(new Vector2d(60,60), Math.toRadians(45))
////                        .turn(Math.toRadians(173)) //Turns to 73
////                        .turn(Math.toRadians(-173)) //Turns back to 250
////                        .turn(Math.toRadians(200)) //Turns to 90
////                        .turn(Math.toRadians(-200)) //Turns back to 250
////                        .turn(Math.toRadians(217)) //Turns to 117
////                        .turn(Math.toRadians(-217)) //Turns back to 250
//
////                        .setTangent(Math.toRadians(20))
////                        .splineToLinearHeading(sample1PosColor, Math.toRadians(80))
////                        .setTangent(Math.toRadians(-100))
////                        .splineToLinearHeading(scorePos, Math.toRadians(-160))
////                        .setTangent(Math.toRadians(20))
////                        .splineToLinearHeading(sample2PosColor, Math.toRadians(40))
////                        .setTangent(Math.toRadians(-140))
////                        .splineToLinearHeading(scorePos, Math.toRadians(-160))
////                        .setTangent(Math.toRadians(15))
////                        .splineToLinearHeading(sample3PosColor, Math.toRadians(30))
////                        .setTangent(Math.toRadians(-150))
////                        .splineToLinearHeading(scorePos, Math.toRadians(-165))
////                        .setTangent(Math.toRadians(45))
////                        .splineToLinearHeading(new Pose2d(-30,-12, Math.toRadians(0)), Math.toRadians(15))
//
//                        .build());
//
//
//        meepMeep.setBackground(MeepMeep.Background.FIELD_INTOTHEDEEP_JUICE_DARK)
//                .setDarkMode(true)
//                .setBackgroundAlpha(0.95f)
//                .addEntity(myBot)
//                .start();
//    }
//}