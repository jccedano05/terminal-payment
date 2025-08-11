package com.jccedano.terminalpayment.repository;


import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class PaymentRepository {
    private static PaymentRepository instance;
    private final MutableLiveData<Double> amount = new MutableLiveData<>(0.0);
    private final MutableLiveData<Double> tip = new MutableLiveData<>(0.0);
    private final MutableLiveData<Double> cardBalance = new MutableLiveData<>(0.0);

    private PaymentRepository() {}

    public static PaymentRepository getInstance() {
        if (instance == null) {
            instance = new PaymentRepository();
        }
        return instance;
    }

    public LiveData<Double> getAmount() { return amount; }
    public void setAmount(double value) { amount.postValue(value); }

    public LiveData<Double> getTip() { return tip; }
    public void setTip(double value) { tip.postValue(value); }

    public LiveData<Double> getCardBalance() { return cardBalance; }
    public void setCardBalance(double value) { cardBalance.postValue(value); }
}
