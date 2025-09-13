package com.car_rental.drivemonitor.view;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.car_rental.drivemonitor.databinding.ActivityRenterRegisterBinding;
import com.car_rental.drivemonitor.model.Renter;
import com.car_rental.drivemonitor.viewmodel.RenterRegisterViewModel;

/**
 * Activity to show UI to add new Renter
 */
public class RenterRegisterActivity  extends AppCompatActivity {
    private ActivityRenterRegisterBinding mBinding;
    private RenterRegisterViewModel mRenterRegisterViewModel;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        mBinding = ActivityRenterRegisterBinding.inflate(getLayoutInflater());
        setContentView(mBinding.getRoot());
        mRenterRegisterViewModel = new RenterRegisterViewModel(this);//new ViewModelProvider(this).get(RenterRegisterViewModel.class);
        mBinding.btnRegister.setOnClickListener(v -> registerRenter());
    }

    /**
     * Method to register new Renetr
     */
    private void registerRenter() {
        String name = mBinding.etRenterName.getText().toString().trim();
        String carId = mBinding.etCarId.getText().toString().trim();
        String speedLimitStr = mBinding.etSpeedLimit.getText().toString().trim();

        if (TextUtils.isEmpty(name) || TextUtils.isEmpty(carId) ||
                TextUtils.isEmpty(speedLimitStr)) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        int speedLimit = Integer.parseInt(speedLimitStr);

        Renter renter = new Renter(
                name,
                carId,
                speedLimit
        );

        mRenterRegisterViewModel.addRenter(renter);
        Toast.makeText(this, "Renter Registered Successfully!", Toast.LENGTH_SHORT).show();
        clearFields();
    }

    private void clearFields() {
        mBinding.etRenterName.setText("");
        mBinding.etCarId.setText("");
        mBinding.etSpeedLimit.setText("");
    }
}
