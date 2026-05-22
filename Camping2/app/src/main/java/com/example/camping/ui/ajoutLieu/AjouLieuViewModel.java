package com.example.camping.ui.ajoutLieu;


        import androidx.lifecycle.LiveData;
        import androidx.lifecycle.MutableLiveData;
        import androidx.lifecycle.ViewModel;

public class AjouLieuViewModel extends ViewModel {

    private MutableLiveData<String> mText;

    public void AjoutLieuViewModel() {
        mText = new MutableLiveData<>();
        mText.setValue("This is AjoutLieu fragment");
    }

    public LiveData<String> getText() {
        return mText;
    }
}