//package org.firstinspires.ftc.teamcode.Autonomous_Test;
//
//import android.content.SharedPreferences;
//
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//import com.qualcomm.robotcore.hardware.HardwareMap;
//
//import java.util.HashMap;
//import java.util.Map;
//
//
//@TeleOp(name="H Autonomous Options", group="Main")
//
//public class H_AutonomousOptions extends OpMode {
//
//    // ADD preference names here
//
////    public static final String PARKING_POS_PREF ="parking position";
////    public static final String PICKUP_PPG_PREF = "pickup_PPG";
////    public static final String PICKUP_PGP_PREF = "pickup_PGP";
////    public static final String PICKUP_GPP_PREF = "pickup_GPP";
////    public static final String PICKUP_CORNER_PREF = "pickup_CORNER";
////    public static final String BASE_PICKUPALL_ROW2_FIRST_PREF = "pickupALL_row2_first";
////    public static final String PICKUP_RANDOMLY_BASE_WALL_PREF = "pickUp_randomly_BASE_WALL";
//    public static final String WELCOME_MESSAGE_PREF = "HERRO, WE ARE HACKING THE MAINFRAME";
//    public static final String START_POS_MODES_PREF = "starting position";
//    public static final String START_DELAY_PREF = "start_delay";
//    public static final String GATE_OPEN_PREF = "Open gate";
//
//
//    public static  final String[] WELCOME_MESSAGE = {"BOBOT", "BOBOT2"};
//    public static final String[] START_POS_MODES = {"RED_NEAR_GOAL"};
//    public static final String[] START_DELAY = {"0", "1", "2", "3", "4", "5",
//            "6","7","8","9","10","11","12","13","14","15",
//            "16","17","18","19","20","21","22"};
//    public static String[] GATE_OPEN = {"TRUE", "FALSE"};
////    public static final String[] BASE_PICKUPALL_ROW2_FIRST = {"TRUE","FALSE"};
////    public static final String[] PICKUP_RANDOMLY_BASE_WALL = {"TRUE","FALSE"};
////public static final String[] PARKING_POS = {"BOTTOM", "TOP"};
////    public static final String[] PICKUP_PPG = {"TRUE","FALSE"};
////    public static final String[] PICKUP_PGP = {"TRUE","FALSE"};
////    public static final String[] PICKUP_GPP = {"TRUE","FALSE"};
////    public static final String[] PICKUP_CORNER = {"TRUE","FALSE"};
//
//    public static Map<String, String[]> prefMap = new HashMap<>();
//    private static final String[] prefKeys = {START_POS_MODES_PREF, START_DELAY_PREF,GATE_OPEN_PREF, WELCOME_MESSAGE_PREF };
//
////    private static final String[] prefKeys = {START_POS_MODES_PREF, START_DELAY_PREF, PARKING_POS_PREF,
////            PICKUP_PPG_PREF, PICKUP_PGP_PREF, PICKUP_GPP_PREF,PICKUP_CORNER_PREF, PICKUP_RANDOMLY_BASE_WALL_PREF,
////            BASE_PICKUPALL_ROW2_FIRST_PREF,GATE_OPEN_PREF };
//
//    private static final String NONE = "";
//    private static int keyIdx = 0;
//
//    //private static String[] prefKeys = prefMap.keySet().toArray(new String[prefMap.keySet().size()]);
//
//    static {
//        // ADD entries to preference map here
//        prefMap.put(WELCOME_MESSAGE_PREF, WELCOME_MESSAGE);
//        prefMap.put(START_POS_MODES_PREF, START_POS_MODES);
//        prefMap.put(START_DELAY_PREF, START_DELAY);
//        prefMap.put(GATE_OPEN_PREF,GATE_OPEN);
////        prefMap.put(PARKING_POS_PREF, PARKING_POS);
////        prefMap.put(PICKUP_PPG_PREF, PICKUP_PPG);
////        prefMap.put(PICKUP_PGP_PREF, PICKUP_PGP);
////        prefMap.put(PICKUP_GPP_PREF, PICKUP_GPP);
////        prefMap.put(PICKUP_CORNER_PREF, PICKUP_CORNER);
////        prefMap.put(BASE_PICKUPALL_ROW2_FIRST_PREF, BASE_PICKUPALL_ROW2_FIRST);
////        prefMap.put(PICKUP_RANDOMLY_BASE_WALL_PREF, PICKUP_RANDOMLY_BASE_WALL);
//    }
//
//    public boolean isUpPressed;
//    public boolean isDownPressed;
//    public boolean isRightPressed;
//    public boolean isLeftPressed;
//    private SharedPreferences prefs;
//    private SharedPreferences.Editor editor;
//    private int selectionIdx = 0;
//
//    public static SharedPreferences getSharedPrefs(HardwareMap hardwareMap) {
//        return hardwareMap.appContext.getSharedPreferences("autonomous", 0);
//    }
//
//    private int getIndex(String val, String[] array) {
//        if (array!=null) {
//            for (int i = 0; i < array.length; i++) {
//                if (array[i].equals(val)) {
//                    return i;
//                }
//            }
//        }
//        return -1;
//    }
//
//    @Override
//    public void init() {
//        prefs = getSharedPrefs(hardwareMap);
//        editor = prefs.edit();
//        editor.apply();
//        for (int i = 0; i < prefKeys.length; i++ ) {
//            telemetry.addData(prefKeys[i], prefs.getString(prefKeys[i], NONE));
//        }
//    }
//
//    @Override
//    public void loop() {
//        displayAll();
//    }
//
//    private void displayAll () {
//        telemetry.clear();
////        telemetry.addData("Choose", "X - accept | Y - change");
////        for (String key : prefs.getAll().keySet()) {
////            telemetry.addData(key, prefs.getString(key, NONE));
////            if(keyIdx == )
////        }
//
//        for (int i = 0; i < prefKeys.length; i++ ) {
//            if (keyIdx == i) {
//                String cap = prefKeys[i].toUpperCase();
//                telemetry.addData("*" + cap + "*", prefs.getString(prefKeys[i], NONE));
//            } else {
//                telemetry.addData(prefKeys[i], prefs.getString(prefKeys[i], NONE));
//            }
//        }
//
//        String key = prefKeys[keyIdx];
//        String[] array = prefMap.get(key);
//
//        if (key != null) {
//            String prefValue = prefs.getString(key, NONE);
//            selectionIdx = getIndex(prefValue, array);
//            updateTelemetry(telemetry);
//        }
//        //accept and no change in current key, move to next key
//        if (gamepad1.dpad_down && !isDownPressed) {
//            int nextKeyIdx = keyIdx+1;
//
//            if (nextKeyIdx >= prefKeys.length && gamepad1.dpad_down) {
//                keyIdx = 0;
//            } else {
//                keyIdx = nextKeyIdx;
//            }
//
//            isDownPressed = true;
//        }
//
//        if (!gamepad1.dpad_down) {
//            isDownPressed = false;
//        }
//
//        if (gamepad1.dpad_up && !isUpPressed) {
//            int nextKeyIdx = keyIdx - 1;
//
//            if (nextKeyIdx < 0 && gamepad1.dpad_up) {
//                keyIdx = prefKeys.length - 1;
//            } else {
//                keyIdx = nextKeyIdx;
//            }
//
//            isUpPressed = true;
//        }
//
//        if (!gamepad1.dpad_up) {
//            isUpPressed = false;
//        }
//
//        //change to next idx in array
//        if (gamepad1.dpad_right && !isRightPressed) {
//            selectionIdx++;  //value[] idx
//
//            if (selectionIdx >= array.length && gamepad1.dpad_right) {
//                selectionIdx = 0;
//            }
//
//            editor.putString(key, array[selectionIdx]);
//            updateAutoPref(key, array[selectionIdx]);
//            editor.apply();
//            isRightPressed = true;
//        }
//
//        if (!gamepad1.dpad_right) {
//            isRightPressed = false;
//        }
//
//        if (gamepad1.dpad_left && !isLeftPressed) {
//            selectionIdx--;  //value[] idx
//
//            if (selectionIdx < 0 && gamepad1.dpad_left) {
//                selectionIdx = array.length-1;
//            }
//
//            editor.putString(key, array[selectionIdx]);
//            updateAutoPref(key, array[selectionIdx]);
//            editor.apply();
//            isLeftPressed = true;
//        }
//
//        if (!gamepad1.dpad_left) {
//            isLeftPressed = false;
//        }
////        if (gamepad1.y && !isYPressed) {
////            isYPressed = true;
////            menuState = State.DisplaySingle;
////        }
////        if (!gamepad1.y) {
////            isYPressed = false;
////        }
//    }
//    void updateAutoPref(String key, String value) {
//        /*
//        if (key.equals(START_POS_MODES_PREF)) {
//            if (value.equals("RED_5") || value.equals("BLUE_5")) {
//                editor.putString(STONE_PREF, "no");
//            }
//            if(value.equals("RED_3") || value.equals("BLUE_3")){
//                editor.putString(STONE_PREF, "group2");
//            }
//            if (value.equals("RED_2") || value.equals("BLUE_2")) {
//                editor.putString(STONE_PREF, "group1"); // default
//            }
//        }
//        if(key.equals(PARKING_ONLY_PREF) && value.equals("yes")) {
//            editor.putString(STONE_PREF, "no");
//            editor.putString(FOUNDATION_PREF, "no move");
//        }
//        if(key.equals(FOUNDATION_PREF) && value.equals("move only")) {
//            editor.putString(STONE_PREF, "no");
//        }
//        */
//    }
//}
//
//
