package com.jccedano.terminalpayment.viewmodel;

import com.jccedano.terminalpayment.repository.PaymentRepository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class PaymentViewModel extends ViewModel {

    private final PaymentRepository repository = PaymentRepository.getInstance();

    public LiveData<Double> getAmount() {
        return repository.getAmount();
    }

    public void setAmount(double value) {
        repository.setAmount(value);
    }

    public LiveData<Double> getTip() {
        return repository.getTip();
    }

    public void setTip(double value) {
        repository.setTip(value);
    }

    public LiveData<Double> getCardBalance() {
        return repository.getCardBalance();
    }

    public void setCardBalance(double value) {
        repository.setCardBalance(value);
    }
}
