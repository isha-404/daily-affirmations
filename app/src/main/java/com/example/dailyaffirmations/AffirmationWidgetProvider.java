package com.example.dailyaffirmations;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;

import java.util.Random;

public class AffirmationWidgetProvider extends AppWidgetProvider {

    @Override
    public void onUpdate(Context context, AppWidgetManager manager, int[] ids) {
        String quote = Quotes.ALL[new Random().nextInt(Quotes.ALL.length)];

        RemoteViews views = new RemoteViews(
                context.getPackageName(), R.layout.widget_affirmation);
        views.setTextViewText(R.id.widgetQuote, quote);

        //added a few lines for widget background
        int[] backgrounds = {
                R.drawable.widget_bg_1,
                R.drawable.widget_bg_2,
                R.drawable.widget_bg_3,
                R.drawable.widget_bg_4
        };
        Random random = new Random();
        views.setImageViewResource(R.id.widgetBg,
                backgrounds[random.nextInt(backgrounds.length)]);

        PendingIntent openApp = PendingIntent.getActivity(
                context, 0,
                new Intent(context, MainActivity.class),
                PendingIntent.FLAG_IMMUTABLE);
        views.setOnClickPendingIntent(R.id.widgetQuote, openApp);

        manager.updateAppWidget(ids, views);
    }
}