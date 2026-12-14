package com.example.dailyaffirmations;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

import android.content.pm.PackageManager;
import android.widget.Toast;

import androidx.core.content.ContextCompat;

import java.util.Random;


public class QuoteNotificationReceiver extends BroadcastReceiver {

    private static final String CHANNEL_ID = "daily_affirmation_channel";

    private String[] quotes = {
            "You’ve got this. Hopefully.",
            "At least you tried. That’s something… right?",
            "You’re doing okay. Probably.",
            "Not every day is precious. Waste today.",
            "You're not behind. Time is an illusion.",
            "Motivation is like caffeine, it only lasts for a short time.",
            "Don't worry, you’ll figure it out… eventually.",
            "Keep going. You're closer than you think. Unless you're lost.",
            "It’s okay to not have everything figured out.",
            "Perfection is overrated. So is getting up on time.",
            "Today is a gift. That's why it’s confusing and came without instructions.",
            "We gon' be alright... eventually... maybe... hopefully?"
    };

    @Override
    public void onReceive(Context context, Intent intent) {
        createNotificationChannel(context);

        // Pick a random quote
        Random random = new Random();
        String quote = quotes[random.nextInt(quotes.length)];

        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_ID)
                .setSmallIcon(R.mipmap.ic_launcher) // app icon
                .setContentTitle("Daily Affirmation")
                .setContentText(quote)
                .setStyle(new NotificationCompat.BigTextStyle().bigText(quote))
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setAutoCancel(true);

        NotificationManagerCompat notificationManager = NotificationManagerCompat.from(context);


        if (ContextCompat.checkSelfPermission(context, android.Manifest.permission.POST_NOTIFICATIONS)
                == PackageManager.PERMISSION_GRANTED) {
            notificationManager.notify(1001, builder.build());
        } else {
            // toast
        }
    }


    private void createNotificationChannel(Context context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            CharSequence name = "Daily Affirmations Channel";
            String description = "Channel for daily affirmation notifications";
            int importance = NotificationManager.IMPORTANCE_DEFAULT;
            NotificationChannel channel = new NotificationChannel(CHANNEL_ID, name, importance);
            channel.setDescription(description);

            NotificationManager notificationManager = context.getSystemService(NotificationManager.class);
            notificationManager.createNotificationChannel(channel);
        }
    }
}
