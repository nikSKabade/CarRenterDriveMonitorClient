package com.car_rental.drivemonitor.viewmodel;

import android.content.Context;

import androidx.lifecycle.ViewModel;

import com.car_rental.drivemonitor.model.Renter;
import com.car_rental.drivemonitor.repository.RenterRegisterRepository;

/**
 * ViewModel class to Update service information to UI and vice versa
 */
public class RenterRegisterViewModel extends ViewModel {

    private RenterRegisterRepository repository;

    public RenterRegisterViewModel(Context context) {
        repository = new RenterRegisterRepository(context);
    }

    /**
     * Method to register new Renter
     * @param renter
     */
    public void addRenter(Renter renter) {
        repository.addRenter(renter);
    }
}
