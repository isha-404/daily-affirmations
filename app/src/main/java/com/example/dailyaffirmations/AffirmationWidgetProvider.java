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

        PendingIntent openApp = PendingIntent.getActivity(
                context, 0,
                new Intent(context, MainActivity.class),
                PendingIntent.FLAG_IMMUTABLE);
        views.setOnClickPendingIntent(R.id.widgetQuote, openApp);

        manager.updateAppWidget(ids, views);
    }
}