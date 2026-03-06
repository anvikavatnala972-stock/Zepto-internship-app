package com.example.zepto;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

import androidx.core.app.NotificationCompat;

public class NotificationHelper {

    private static final String CHANNEL_ID = "order_channel";
    private static final String CHANNEL_NAME = "Order Notifications";
    private static int notificationId = 1;


    public static void showOrderPlacedNotification(Context context) {
        showNotification(
                context,
                "Order Placed Successfully! 🎉",
                "Your order is confirmed and will be delivered soon."
        );
    }

    // ✅ Show Order Out for Delivery Notification
    public static void showOutForDeliveryNotification(Context context) {
        showNotification(
                context,
                "Out for Delivery! 🚚",
                "Your order is on the way. Get ready!"
        );
    }

    // ✅ Show Order Delivered Notification
    public static void showOrderDeliveredNotification(Context context) {
        showNotification(
                context,
                "Order Delivered! ✅",
                "Your order has been delivered. Enjoy!"
        );
    }

    // ✅ Main method that builds and shows notification
    private static void showNotification(Context context, String title, String message) {

        // When user taps notification → open OrdersActivity
        Intent intent = new Intent(context, OrdersActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);

        PendingIntent pendingIntent = PendingIntent.getActivity(
                context, notificationId, intent,
                PendingIntent.FLAG_ONE_SHOT | PendingIntent.FLAG_IMMUTABLE
        );

        // Build notification
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_ID)
                .setSmallIcon(R.drawable.baseline_snooze_24)
                .setContentTitle(title)
                .setContentText(message)
                .setAutoCancel(true)
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setContentIntent(pendingIntent);

        NotificationManager manager = (NotificationManager)
                context.getSystemService(Context.NOTIFICATION_SERVICE);

        // For Android 8 and above
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID,
                    CHANNEL_NAME,
                    NotificationManager.IMPORTANCE_HIGH
            );
            manager.createNotificationChannel(channel);
        }

        // Show notification with unique id
        manager.notify(notificationId++, builder.build());
    }
}