//package com.example.meepmeeptesting;
//
//import com.acmerobotics.roadrunner.geometry.Pose2d;
//import com.acmerobotics.roadrunner.geometry.Vector2d;
//
//import org.rowlandhall.meepmeep.MeepMeep;
//import org.rowlandhall.meepmeep.roadrunner.DefaultBotBuilder;
//import org.rowlandhall.meepmeep.roadrunner.entity.RoadRunnerBotEntity;
//public class MeepMeepRightPark {
//
//    public static Vector2d hangingPos = new Vector2d(0, -33);
//    public static Vector2d backAwayPos1 = new Vector2d(-30, -33);
//    public static Pose2d sample1Pos = new Pose2d(-36, -24, Math.toRadians(180));
//    public static Pose2d scorePos = new Pose2d(-55, -55, Math.toRadians(225));
//    public static Pose2d sample2Pos = new Pose2d(-47, -24, Math.toRadians(180));
//    public static Pose2d sample3Pos = new Pose2d(-58, -24, Math.toRadians(180));
//    public static Pose2d backAwayPos2 = new Pose2d(-34, -35, Math.toRadians(180));
//    public static void main(String[] args) {
//        // Declare a MeepMeep instance
//        // With a field size of 800 pixels
//        MeepMeep meepMeep = new MeepMeep(800);
//
//        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep)
//                // Required: Set bot constraints: maxVel, maxAccel, maxAngVel, maxAngAccel, track width
//                .setConstraints(60, 60, Math.toRadians(180), Math.toRadians(180), 15)
//                // Option: Set theme. Default = ColorSchemeRedDark()
//                .followTrajectorySequence(drive ->
//                        drive.trajectorySequenceBuilder(new Pose2d(12, -58, Math.toRadians(90)))
//                                .lineToConstantHeading(new Vector2d(60,-58))
//                                //.splineToConstantHeading(hangingPos, Math.toRadians(90))
////                                .lineToLinearHeading(scorePos)
//////                                Use this if we're able to hang the specimen
//////                                .lineToConstantHeading(backAwayPos1)
////                                .lineToLinearHeading(backAwayPos2)
////                                .lineToLinearHeading(sample1Pos)
////                                .lineToLinearHeading(scorePos)
////                                .lineToLinearHeading(sample1Pos)
////                                .lineToLinearHeading(sample2Pos)
////                                .lineToLinearHeading(scorePos)
////                                .lineToLinearHeading(sample2Pos)
////                                .lineToLinearHeading(sample3Pos)
////                                .lineToLinearHeading(scorePos)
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