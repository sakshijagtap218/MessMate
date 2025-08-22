package com.sparkstudio.messmate;
import android.content.Context;
import android.content.SharedPreferences;

public class SharedPrefrence {

    private static final String PREF_NAME = "user_pref";
    private static final String KEY_IS_LOGGED_IN = "is_logged_in";
    private static final String KEY_NAME = "name";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_PASSWORD = "password";

    SharedPreferences pref;
    SharedPreferences.Editor editor;

    public SharedPrefrence(Context context) {
        pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = pref.edit();
    }

    public void registerUser(String name, String email, String password) {
        editor.putString(KEY_NAME, name);
        editor.putString(KEY_EMAIL, email);
        editor.putString(KEY_PASSWORD, password);
        editor.apply();
    }

    public boolean login(String email, String password) {
        return email.equals(pref.getString(KEY_EMAIL, "")) &&
                password.equals(pref.getString(KEY_PASSWORD, ""));
    }

    public void setLoggedIn(boolean status) {
        editor.putBoolean(KEY_IS_LOGGED_IN, status);
        editor.apply();
    }

    public boolean isLoggedIn() {
        return pref.getBoolean(KEY_IS_LOGGED_IN, false);
    }

    public String getName() {
        return pref.getString(KEY_NAME, "User");
    }

    public void logout() {
        editor.clear();
        editor.apply();
    }
}


