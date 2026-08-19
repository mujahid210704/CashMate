package com.example.cashmate;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.widget.RemoteViews;

public class CashWidget
        extends AppWidgetProvider {

    @Override
    public void onUpdate(
            Context context,
            AppWidgetManager appWidgetManager,
            int[] appWidgetIds) {

        for (int id : appWidgetIds) {

            RemoteViews views =
                    new RemoteViews(
                            context.getPackageName(),
                            R.layout.widget_cash
                    );

            views.setTextViewText(
                    R.id.txtSaldo,
                    "Saldo: Rp 1.500.000"
            );

            appWidgetManager
                    .updateAppWidget(
                            id,
                            views
                    );
        }
    }
}