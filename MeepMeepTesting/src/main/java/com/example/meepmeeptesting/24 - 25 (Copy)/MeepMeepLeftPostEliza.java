//package com.example.meepmeeptesting;
//
//import com.acmerobotics.roadrunner.geometry.Pose2d;
//import com.acmerobotics.roadrunner.geometry.Vector2d;
//
//import org.rowlandhall.meepmeep.MeepMeep;
//import org.rowlandhall.meepmeep.roadrunner.DefaultBotBuilder;
//import org.rowlandhall.meepmeep.roadrunner.entity.RoadRunnerBotEntity;
//
//public class MeepMeepLeftPostEliza {
//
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
//
////    public static Vector2d hangingPos = new Vector2d(0, -33);
////    public static Vector2d backAwayPos1 = new Vector2d(-30, -33);
////    public static Pose2d scorePos = new Vector2d(-55, -55, Math.toRadians(45));
////    public static Pose2d backAwayPos2 = new Vector2d(-34, -35, Math.toRadians(180));
////    public static Pose2d sample1Pos = new Vector2d(-47, -38, Math.toRadians(90));
////    public static Pose2d sample2Pos = new Vector2d(-58, -38, Math.toRadians(90));
////    public static Pose2d sample3Pos = new Vector2d(-56, -24, Math.toRadians(180));
////
////    public static Pose2d sample1PosColor = new Vector2d(36, -24);
////    public static Pose2d sample2PosColor = new Vector2d(47, -24);
////    public static Pose2d sample3PosColor = new Vector2d(56, -24;
////    public static Pose2d backAwayPos2Color = new Vector2d(34,-39);
////    public static Pose2d backAwayPos1Color = new Vector2d(32, -37);
////
//
//
//    public static void main(String[] args) {
//        // Declare a MeepMeep instance
//        // With a field size of 800 pixels
//        MeepMeep meepMeep = new MeepMeep(700);
//
//        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep).setDimensions(16.25, 18)
//                // Required: Set bot constraints: maxVel, maxAccel, maxAngVel, maxAngAccel, track width
//                .setConstraints(60, 60, Math.toRadians(180), Math.toRadians(180), 15)
//                // Option: Set theme. Default = ColorSchemeRedDark()
//                .followTrajectorySequence(drive ->
//                        drive.trajectorySequenceBuilder(new Pose2d(-14, -63.5, Math.toRadians(0)))
//////                                Use this if we're hanging
//////                                .splineToConstantHeading(hangingPos, Math.toRadians(90))
////                                .lineToLinearHeading(scorePos)
//////                                Use this if we're hanging
//////                                .lineToConstantHeading(backAwayPos1)
//
////                                .lineToLinearHeading(new Pose2d(-52,-60.4, Math.toRadians(0)))
////                                .lineToLinearHeading(new Pose2d(100,100,Math.toRadians(90)))
//
//                                .setTangent(Math.toRadians(0))
//                                .splineToLinearHeading(scorePos, Math.toRadians(0))
////                                .lineToLinearHeading(backAwayPos2)
//                                .setTangent(Math.toRadians(90))
//
//                                .splineToLinearHeading(sample1Pos, Math.toRadians(90))
//                                .splineToLinearHeading(scorePos, Math.toRadians(90))
////                                .lineToLinearHeading(sample1Pos)
//                                .setTangent(Math.toRadians(90))
//
//                                .splineToLinearHeading(sample2Pos, Math.toRadians(90))
//                                .splineToLinearHeading(scorePos, Math.toRadians(90))
////                                .lineToLinearHeading(new Pose2d(-47, -32, Math.toRadians(180)))
////                                .lineToLinearHeading(sample3Pos)
//                                .setTangent(Math.toRadians(90))
//                                .splineToLinearHeading(sample3Pos, Math.toRadians(90))
//                                .setTangent(Math.toRadians(0))
//                                .splineToLinearHeading(scorePos, Math.toRadians(90))
//                                .setTangent(Math.toRadians(20))
//                                .splineToLinearHeading(sample1PosColor, Math.toRadians(80))
////                                .lineToLinearHeading(backAwayPos2Color)
////                                .lineToLinearHeading(sample1PosColor)
////                                .lineToLinearHeading(backAwayPos2Color)
//                                .setTangent(Math.toRadians(-100))
//                                .splineToLinearHeading(scorePos, Math.toRadians(-160))
////                                .lineToLinearHeading(scorePos)
////                                .lineToLinearHeading(backAwayPos2Color)
////                                .lineToLinearHeading(sample2PosColor)
//                                .setTangent(Math.toRadians(20))
//                                .splineToLinearHeading(sample2PosColor, Math.toRadians(40))
////                                .lineToLinearHeading(backAwayPos1Color)
////                                .lineToLinearHeading(scorePos)
//                                .setTangent(Math.toRadians(-140))
//                                .splineToLinearHeading(scorePos, Math.toRadians(-160))
////                                .lineToLinearHeading(backAwayPos1Color)
////                                .lineToLinearHeading(sample3PosColor)
//                                .setTangent(Math.toRadians(15))
//                                .splineToLinearHeading(sample3PosColor, Math.toRadians(30))
////                                .lineToLinearHeading(backAwayPos1Color)
////                                .lineToLinearHeading(scorePos)
//                                .setTangent(Math.toRadians(-150))
//                                .splineToLinearHeading(scorePos, Math.toRadians(-165))
////                                .lineToLinearHeading(new Pose2d(56, -56, Math.toRadians(90)))
//                                .setTangent(Math.toRadians(45))
//                                .splineToLinearHeading(new Pose2d(-30,-12, Math.toRadians(0)), Math.toRadians(15))
//                                .build()
//                );
//
//        meepMeep.setBackground(MeepMeep.Background.FIELD_INTOTHEDEEP_JUICE_DARK)
//                .setDarkMode(true)
//                .setBackgroundAlpha(0.95f)
//                .addEntity(myBot)
//                .start();
//    }
//}