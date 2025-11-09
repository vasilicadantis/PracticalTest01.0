package ro.pub.cs.systems.eim.practicaltest01;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Button;
import android.view.View;

public class PracticalTest01MainActivity extends AppCompatActivity {

    private EditText leftEditText;
    private EditText rightEditText;
    private Button pressMeButton, pressMeTooButton;
    //private Button navigateToSecondaryActivityButton;

    //private int serviceStatus = Constants.SERVICE_STOPPED;

    //private IntentFilter intentFilter = new IntentFilter();

    private ButtonClickListener buttonClickListener = new ButtonClickListener();
    private class ButtonClickListener implements View.OnClickListener {

        @Override
        public void onClick(View view) {
            int leftNumberOfClicks = 0;
            int rightNumberOfClicks = 0;

            try {
                leftNumberOfClicks = Integer.parseInt(leftEditText.getText().toString());
                rightNumberOfClicks = Integer.parseInt(rightEditText.getText().toString());
            } catch (NumberFormatException e) {
                // Log the error or handle it gracefully
                e.printStackTrace();
            }


            int viewId = view.getId();
            if (viewId == R.id.press_me_button) {
                leftNumberOfClicks++;
                leftEditText.setText(String.valueOf(leftNumberOfClicks));
            } else if (viewId == R.id.press_me_too_button) {
                rightNumberOfClicks++;
                rightEditText.setText(String.valueOf(rightNumberOfClicks));
            }
//                case R.id.navigate_to_secondary_activity_button:
//                    Intent intent = new Intent(getApplicationContext(), PracticalTest01SecondaryActivity.class);
//                    int numberOfClicks = Integer.parseInt(leftEditText.getText().toString()) +
//                            Integer.parseInt(rightEditText.getText().toString());
//                    intent.putExtra(Constants.NUMBER_OF_CLICKS, numberOfClicks);
//                    startActivityForResult(intent, Constants.SECONDARY_ACTIVITY_REQUEST_CODE);
//                    break;
            //           }
//            if (leftNumberOfClicks + rightNumberOfClicks > Constants.NUMBER_OF_CLICKS_THRESHOLD
//                    && serviceStatus == Constants.SERVICE_STOPPED) {
//                Intent intent = new Intent(getApplicationContext(), PracticalTest01Service.class);
//                intent.putExtra(Constants.FIRST_NUMBER, leftNumberOfClicks);
//                intent.putExtra(Constants.SECOND_NUMBER, rightNumberOfClicks);
//                getApplicationContext().startService(intent);
//                serviceStatus = Constants.SERVICE_STARTED;
//            }
        }
    }

//    private MessageBroadcastReceiver messageBroadcastReceiver = new MessageBroadcastReceiver();
//    private class MessageBroadcastReceiver extends BroadcastReceiver {
//        @Override
//        public void onReceive(Context context, Intent intent) {
//            Log.d(Constants.BROADCAST_RECEIVER_TAG, intent.getStringExtra(Constants.BROADCAST_RECEIVER_EXTRA));
//        }
//    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_practical_test01_main);

        leftEditText = (EditText)findViewById(R.id.left_edit_text);
        rightEditText = (EditText)findViewById(R.id.right_edit_text);
        pressMeButton = (Button)findViewById(R.id.press_me_button);
        pressMeButton.setOnClickListener(buttonClickListener);
        pressMeTooButton = (Button)findViewById(R.id.press_me_too_button);
        pressMeTooButton.setOnClickListener(buttonClickListener);

        // We only set the initial values to 0 if the activity is being created for the first time.
        // If savedInstanceState is not null, it means the activity is being restored,
        // and the onRestoreInstanceState() method will handle populating the fields.
        if (savedInstanceState != null) {
            if (savedInstanceState.containsKey(Constants.LEFT_COUNT)) {
                leftEditText.setText(savedInstanceState.getString(Constants.LEFT_COUNT));
            } else {
                leftEditText.setText(String.valueOf(0));
            }
            if (savedInstanceState.containsKey(Constants.RIGHT_COUNT)) {
                rightEditText.setText(savedInstanceState.getString(Constants.RIGHT_COUNT));
            } else {
                rightEditText.setText(String.valueOf(0));
            }
        } else {
            leftEditText.setText(String.valueOf(0));
            rightEditText.setText(String.valueOf(0));
        }
    }

//        navigateToSecondaryActivityButton = (Button)findViewById(R.id.navigate_to_secondary_activity_button);
//        navigateToSecondaryActivityButton.setOnClickListener(buttonClickListener);
//
//        for (int index = 0; index < Constants.actionTypes.length; index++) {
//            intentFilter.addAction(Constants.actionTypes[index]);
//        }


    @Override
    protected void onResume() {
        super.onResume();
//        registerReceiver(messageBroadcastReceiver, intentFilter);
    }

    @Override
    protected void onPause() {
//        unregisterReceiver(messageBroadcastReceiver);
        super.onPause();
    }

    @Override
    protected void onDestroy() {
//        Intent intent = new Intent(this, PracticalTest01Service.class);
//        stopService(intent);
        super.onDestroy();
    }

    @Override
    public void onSaveInstanceState(Bundle savedInstanceState) {
        super.onSaveInstanceState(savedInstanceState);
        savedInstanceState.putString(Constants.LEFT_COUNT, leftEditText.getText().toString());
        savedInstanceState.putString(Constants.RIGHT_COUNT, rightEditText.getText().toString());
    }

    @Override
    public void onRestoreInstanceState(Bundle savedInstanceState) {
        // It's a good practice to call the superclass implementation first
        super.onRestoreInstanceState(savedInstanceState);

        if (savedInstanceState.containsKey(Constants.LEFT_COUNT)) {
            leftEditText.setText(savedInstanceState.getString(Constants.LEFT_COUNT));
        } else {
            leftEditText.setText(String.valueOf(0));
        }
        if (savedInstanceState.containsKey(Constants.RIGHT_COUNT)) {
            rightEditText.setText(savedInstanceState.getString(Constants.RIGHT_COUNT));
        } else {
            rightEditText.setText(String.valueOf(0));
        }
    }

//    @Override
//    public void onActivityResult(int requestCode, int resultCode, Intent intent) {
//        if (requestCode == Constants.SECONDARY_ACTIVITY_REQUEST_CODE) {
//            Toast.makeText(this, "The activity returned with result " + resultCode, Toast.LENGTH_LONG).show();
//        }
//    }
}
