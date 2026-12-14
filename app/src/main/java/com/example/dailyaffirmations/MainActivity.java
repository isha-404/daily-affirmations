package com.example.dailyaffirmations;

import android.Manifest;
import android.app.AlarmManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.Calendar;

import android.app.AlertDialog;
import android.os.Handler;
import android.view.MotionEvent;

//new imports
import android.os.Handler;
import android.os.Looper;
import android.view.ViewConfiguration;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private String[] quotes = Quotes.ALL;

    private String[] secretQuotes = {
            "You tapped seven times. Seeking answers or just bored?",
            // "Achievement unlocked: Tapping enthusiast.",
            "This thing doesn’t exist. But here we are.",
            "Congratulations, you found nothing.",
            //"Nice try. No bonus points though.",
            "Stop it. You're making the code nervous.",
            //"This is what happens when curiosity wins.",
            "Your fingers are clearly bored.",
            // "Triple threat energy 💅",
            "Yes. This is your sign. Of what? No clue.",
            "If you were hoping for a reward… this is it.",
            "Plot twist: There was no twist.",
            "Your enthusiasm is noted. And ignored",
            "Guess what you won? The same screen again.",
            "Do you feel accomplished? You shouldn’t.",
            "Your dedication is pointless-ly inspiring"
    };

    private List<Integer> backgroundList;
    private int bgIndex = 0;
    private Random rand = new Random();

    private ActivityResultLauncher<String> requestPermissionLauncher;

    private Handler idleHandler = new Handler();
    private Runnable idleRunnable = () -> runOnUiThread(this::showAchievementDialog);

    private long lastQuoteTapTime = 0;
    private int quoteTapCount = 0;

    private RelativeLayout mainLayout;

    private int currentIndex = 0;

    private TextView quoteTextView;
    private List<String> quoteList;

    //added new variables under this

    private Handler longPressHandler = new Handler(Looper.getMainLooper());

    private boolean isLongPress = false;
    private boolean touchMoved = false;

    private float touchStartX;
    private float touchStartY;

    private Runnable firstLongPressMessage;
    private Runnable secondLongPressMessage;
    private Runnable thirdLongPressMessage;

    //till here.


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        quoteTextView = findViewById(R.id.quoteTextView);
        ImageView settingsIcon = findViewById(R.id.settingsIcon);


        settingsIcon.setOnClickListener(v -> {
            new AlertDialog.Builder(MainActivity.this)
                    .setTitle("Settings?")
                    .setMessage("In this Economy??")
                    .setPositiveButton("BRO!", (dialog, which) -> {
                        // Optional second troll dialog
//                        new AlertDialog.Builder(MainActivity.this)
//                                .setTitle("Still here?")
//                                .setMessage("Told you there's nothing")
//                                .setPositiveButton("Fine...", null)
//                                .show();
                    })
                    .setNegativeButton("Why this button??", (dialog, which) -> {
                        new AlertDialog.Builder(MainActivity.this)
                                .setTitle("Well..")
                                .setMessage("It’s here to confuse you :)")
                                .setPositiveButton("OKAY!", null)
                                .show();
                    })
                    .show();
        });


        // final Button nextButton = findViewById(R.id.nextButton);
        mainLayout = findViewById(R.id.mainLayout);

        quoteList = Arrays.asList(quotes);


        mainLayout.setOnTouchListener(new View.OnTouchListener() {

            @Override
            public boolean onTouch(View v, MotionEvent event) {

                switch (event.getAction()) {

                    case MotionEvent.ACTION_DOWN:

                        touchStartX = event.getX();
                        touchStartY = event.getY();

                        isLongPress = false;
                        touchMoved = false;

                        firstLongPressMessage = new Runnable() {
                            @Override
                            public void run() {
                                isLongPress = true;
                                Toast.makeText(MainActivity.this,
                                        "You can let go now.",
                                        Toast.LENGTH_SHORT).show();
                            }
                        };

                        secondLongPressMessage = new Runnable() {
                            @Override
                            public void run() {
                                Toast.makeText(MainActivity.this,
                                        "Seriously.",
                                        Toast.LENGTH_SHORT).show();
                            }
                        };

                        thirdLongPressMessage = new Runnable() {
                            @Override
                            public void run() {
                                Toast.makeText(MainActivity.this,
                                        "I SAID LET GO.",
                                        Toast.LENGTH_SHORT).show();
                            }
                        };

                        longPressHandler.postDelayed(firstLongPressMessage, 1500);
                        longPressHandler.postDelayed(secondLongPressMessage, 2500);
                        longPressHandler.postDelayed(thirdLongPressMessage, 3500);

                        return true;


                    case MotionEvent.ACTION_MOVE:

                        float moveX = event.getX();
                        float moveY = event.getY();

                        float distanceX = Math.abs(moveX - touchStartX);
                        float distanceY = Math.abs(moveY - touchStartY);

                        int touchSlop =
                                ViewConfiguration.get(v.getContext()).getScaledTouchSlop();

                        if (distanceX > touchSlop || distanceY > touchSlop) {

                            touchMoved = true;

                            longPressHandler.removeCallbacks(firstLongPressMessage);
                            longPressHandler.removeCallbacks(secondLongPressMessage);
                            longPressHandler.removeCallbacks(thirdLongPressMessage);
                        }

                        return true;


                    case MotionEvent.ACTION_UP:

                        longPressHandler.removeCallbacks(firstLongPressMessage);
                        longPressHandler.removeCallbacks(secondLongPressMessage);
                        longPressHandler.removeCallbacks(thirdLongPressMessage);

                        if (isLongPress) {

                            Toast.makeText(MainActivity.this,
                                    "Thank you.",
                                    Toast.LENGTH_SHORT).show();

                            showButterfly();

                        } else if (!touchMoved) {

                            float x = event.getX();
                            float screenWidth = v.getWidth();

                            if (x < screenWidth / 2) {
                                showPreviousQuote();
                            } else {
                                showNextQuote();
                            }
                        }

                        return true;


                    case MotionEvent.ACTION_CANCEL:

                        longPressHandler.removeCallbacks(firstLongPressMessage);
                        longPressHandler.removeCallbacks(secondLongPressMessage);
                        longPressHandler.removeCallbacks(thirdLongPressMessage);

                        return true;
                }

                return true;
            }
        });


        Integer[] backgrounds = {
                R.drawable.bg_1,
                R.drawable.bg_2,
                R.drawable.bg_3,
                R.drawable.bg_4,
                R.drawable.bg_5,
                R.drawable.bg_6,
                R.drawable.bg_7,
                R.drawable.bg_8,
                R.drawable.bg_9,
                R.drawable.bg_10,
                R.drawable.bg_11,
                R.drawable.bg_12,
                R.drawable.bg_13,
                R.drawable.bg_14,
                R.drawable.bg_15,
                R.drawable.bg_16,
                R.drawable.bg_17,
                R.drawable.bg_18,
                R.drawable.bg_19,
                R.drawable.bg_20,
                R.drawable.bg_21,
        };

        backgroundList = new ArrayList<>(Arrays.asList(backgrounds));
        Collections.shuffle(backgroundList);

        // Show first quote and background
//        quoteTextView.setText(quotes[rand.nextInt(quotes.length)]);
//        mainLayout.setBackgroundResource(backgroundList.get(0));

        currentIndex = rand.nextInt(quotes.length);
        quoteTextView.setText(quotes[currentIndex]);

//        nextButton.setOnClickListener(v -> {
//            Animation fadeOut = AnimationUtils.loadAnimation(MainActivity.this, R.anim.fade_out);
//            Animation fadeIn = AnimationUtils.loadAnimation(MainActivity.this, R.anim.fade_in);
//
//            quoteTextView.startAnimation(fadeOut);
//
//            fadeOut.setAnimationListener(new Animation.AnimationListener() {
//                @Override
//                public void onAnimationStart(Animation animation) {
//                }
//
//                @Override
//                public void onAnimationEnd(Animation animation) {
//                    quoteTextView.setText(quotes[rand.nextInt(quotes.length)]);
//                    bgIndex = (bgIndex + 1) % backgroundList.size();
//                    mainLayout.setBackgroundResource(backgroundList.get(bgIndex));
//                    quoteTextView.startAnimation(fadeIn);
//                }
//
//                @Override
//                public void onAnimationRepeat(Animation animation) {
//                }
//            });
//        });

        quoteTextView.setOnClickListener(v -> {
            long currentTime = System.currentTimeMillis();

            if (currentTime - lastQuoteTapTime <= 5000) {
                quoteTapCount++;
            } else {
                quoteTapCount = 1;
            }

            lastQuoteTapTime = currentTime;

            if (quoteTapCount == 7) {
                String secretQuote = secretQuotes[rand.nextInt(secretQuotes.length)];

                new AlertDialog.Builder(MainActivity.this)
                        .setTitle("Developers Option... Just Kidding!!")
                        .setMessage(secretQuote)
                        .setPositiveButton("Nice!!", null)
                        .show();

                quoteTapCount = 0; // reset
            }
        });


        // Initialize permission request launcher for Android 13+
        requestPermissionLauncher = registerForActivityResult(
                new ActivityResultContracts.RequestPermission(),
                isGranted -> {
                    if (isGranted) {
                        scheduleDailyNotification();
                    }
                });

        checkNotificationPermissionAndSchedule();
    }


    private void showNextQuote() {
        Animation fadeOut = AnimationUtils.loadAnimation(this, R.anim.fade_out);
        Animation fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in);

        quoteTextView.startAnimation(fadeOut);

        fadeOut.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {
            }

            @Override
            public void onAnimationEnd(Animation animation) {
                // Change quote
                currentIndex = (currentIndex + 1) % quoteList.size();
                quoteTextView.setText(quoteList.get(currentIndex));

                // Change background
                bgIndex = (bgIndex + 1) % backgroundList.size();
                mainLayout.setBackgroundResource(backgroundList.get(bgIndex));

                // Fade in
                quoteTextView.startAnimation(fadeIn);
            }

            @Override
            public void onAnimationRepeat(Animation animation) {
            }
        });
    }

    private void showPreviousQuote() {
        Animation fadeOut = AnimationUtils.loadAnimation(this, R.anim.fade_out);
        Animation fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in);

        quoteTextView.startAnimation(fadeOut);

        fadeOut.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {
            }

            @Override
            public void onAnimationEnd(Animation animation) {
                // Change quote
                currentIndex = (currentIndex - 1 + quoteList.size()) % quoteList.size();
                quoteTextView.setText(quoteList.get(currentIndex));

                // Change background
                bgIndex = (bgIndex - 1 + backgroundList.size()) % backgroundList.size();
                mainLayout.setBackgroundResource(backgroundList.get(bgIndex));

                // Fade in
                quoteTextView.startAnimation(fadeIn);
            }

            @Override
            public void onAnimationRepeat(Animation animation) {
            }
        });
    }

    // new method showbutterfly added
    private void showButterfly() {

        final TextView butterfly = new TextView(this);

        //added one new line
        int size = (int) (48 * getResources().getDisplayMetrics().density);
        //below is the old code

        butterfly.setText("🦋");
        butterfly.setTextSize(30);
        butterfly.setGravity(Gravity.CENTER);

        int maxX = Math.max(1, mainLayout.getWidth() - size);
        int maxY = Math.max(1, mainLayout.getHeight() - size);

        Random random = new Random();

        int randomX = random.nextInt(maxX);
        int randomY = random.nextInt(maxY);

        RelativeLayout.LayoutParams params =
                new RelativeLayout.LayoutParams(
                        size, size
                );

        params.leftMargin = randomX;
        params.topMargin = randomY;

        mainLayout.addView(butterfly, params);

        mainLayout.postDelayed(new Runnable() {
            @Override
            public void run() {
                mainLayout.removeView(butterfly);
            }
        }, 3000);
    }

    private void checkNotificationPermissionAndSchedule() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) { // Android 13+
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                    == PackageManager.PERMISSION_GRANTED) {
                scheduleDailyNotification();
            } else {
                requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS);
            }
        } else {
            // Permissions not required below Android 13
            scheduleDailyNotification();
        }
    }

    private void scheduleDailyNotification() {
        AlarmManager alarmManager = (AlarmManager) getSystemService(ALARM_SERVICE);

        Intent intent = new Intent(this, QuoteNotificationReceiver.class);
        PendingIntent pendingIntent = PendingIntent.getBroadcast(this, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_MUTABLE);


        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.HOUR_OF_DAY, 9);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);


        if (calendar.getTimeInMillis() < System.currentTimeMillis()) {
            calendar.add(Calendar.DAY_OF_YEAR, 1);
        }


        alarmManager.setInexactRepeating(AlarmManager.RTC_WAKEUP,
                calendar.getTimeInMillis(),
                AlarmManager.INTERVAL_DAY,
                pendingIntent);
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent event) {
        idleHandler.removeCallbacks(idleRunnable);
        idleHandler.postDelayed(idleRunnable, 30000); //30 secs
        return super.dispatchTouchEvent(event);
    }

    @Override
    protected void onResume() {
        super.onResume();
        idleHandler.postDelayed(idleRunnable, 30000);
    }

    @Override
    protected void onPause() {
        super.onPause();
        idleHandler.removeCallbacks(idleRunnable);
    }

    //leaving toast
    @Override
    protected void onStop() {
        super.onStop();

        if (!isChangingConfigurations()) { // ignore screen rotation
            String[] goodbyes = {
                    "Leaving?!",
                    "Oh. Okay then.",
                    "You have somewhere better to be?",
                    "We'll pretend that didn't happen.",
                    "I see how it is.",
                    "Not even a goodbye?",
                    "Interesting choice.",
                    "Well, this is awkward.",
                    "I wasn't done talking.",
                    "Guess I'll talk to the wallpaper.",
                    "Was it something I said?",
                    "Okay, dramatic exit.",
                    "Right. So we're doing this.",
                    "Betrayal. Noted.",
                    "I'll be here. Unfortunately.",
                    "Don't worry. I didn't need you anyway.",
                    "Et tu, user?"
            };

            Toast.makeText(getApplicationContext(),
                    goodbyes[rand.nextInt(goodbyes.length)],
                    Toast.LENGTH_SHORT).show();
        }
    }

    private void showAchievementDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Hey! Achievement Unlocked!")
                .setMessage("Got Lost In your Thoughts!!")
                .setPositiveButton("Umm..Thanks?", null)
                .setNegativeButton("What?", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        new AlertDialog.Builder(MainActivity.this)
                                .setTitle("Woah!?")
                                .setMessage("WHAT WHAT??")
                                .setPositiveButton("WHAT WHAT WHAT?", null)
                                .show();
                    }
                })
                .show();
    }
}
