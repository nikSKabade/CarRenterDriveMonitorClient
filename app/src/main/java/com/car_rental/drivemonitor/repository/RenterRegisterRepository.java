package com.car_rental.drivemonitor.repository;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;

import com.car_rental.drivemonitor.R;
import com.car_rental.drivemonitor.model.Alert;
import com.car_rental.drivemonitor.model.Renter;
import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

/**
 * Repository class to for firebase service communicaction
 */
public class RenterRegisterRepository {

    private DatabaseReference renterRef;
    private DatabaseReference alertRef;
    private Context mContext;

    public RenterRegisterRepository(Context context) {
        mContext = context;
        renterRef = FirebaseDatabase.getInstance("https://rentalcardrivemonitor-ff2d1-default-rtdb.asia-southeast1.firebasedatabase.app/").getReference("renters");
        alertRef = FirebaseDatabase.getInstance("https://rentalcardrivemonitor-ff2d1-default-rtdb.asia-southeast1.firebasedatabase.app/").getReference("alerts");
        registerForAlertListener();
    }

    /**
     * Method to register new renter, which Car rent company can add from Mobile application
     * @param renter
     */
    public void addRenter(Renter renter) {
        renterRef.child(renter.getCarId()).setValue(renter);
    }

    /**
     * Listener for Alert - alert will be set from CarService which will be implemeented in AAOS code base which send alert to firebase,
     * eventually it will send Mobile application
     */
    private void registerForAlertListener() {
        alertRef.addChildEventListener(new ChildEventListener() {
            @Override
            public void onChildAdded(@NonNull DataSnapshot snapshot, @Nullable String previousChildName) {
                Alert alert = snapshot.getValue(Alert.class);
                showNotification(alert.getCarId() + alert.getMessage());
               // Toast.makeText(mContext, "Speed violation" + alert.getCarId(), Toast.LENGTH_LONG).show();
            }

            @Override
            public void onChildChanged(@NonNull DataSnapshot snapshot, @Nullable String previousChildName) {
                Alert alert = snapshot.getValue(Alert.class);
                showNotification(alert.getCarId() + alert.getMessage());
                //Toast.makeText(mContext, "Speed violation" + alert.getCarId(), Toast.LENGTH_LONG).show();
            }

            @Override
            public void onChildRemoved(@NonNull DataSnapshot snapshot) {
            }

            @Override
            public void onChildMoved(@NonNull DataSnapshot snapshot, @Nullable String previousChildName) {
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
            }
        });
    }

    /**
     * Method to show Notification.
     * We can also use foreground service for it to show notification even if app is in background
     * @param message
     */
    private void showNotification(String message) {
        NotificationManager manager = (NotificationManager) mContext.getSystemService(Context.NOTIFICATION_SERVICE);
        String channelId = "alerts_channel";

        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(channelId, "Alerts", NotificationManager.IMPORTANCE_HIGH);
            manager.createNotificationChannel(channel);
        }

        NotificationCompat.Builder builder = new NotificationCompat.Builder(mContext, channelId)
                .setSmallIcon(R.drawable.ic_launcher_background) // use your own icon
                .setContentTitle("Speed Alert")
                .setContentText(message)
                .setPriority(NotificationCompat.PRIORITY_HIGH);

        manager.notify((int) System.currentTimeMillis(), builder.build());

    }
}
