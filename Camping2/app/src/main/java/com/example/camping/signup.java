package com.example.camping;


import android.content.Context;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class signup extends AppCompatActivity {
    private Context context;
    DataBaseHelper helper = new DataBaseHelper(context, DATABASE_NAME, this, DATABASE_VERSION);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        //to link to the second activity
        TextView loginScreen = (TextView) findViewById(R.id.link_to_login);
        // Listening to Login Screen link
        loginScreen.setOnClickListener(new View.OnClickListener() {

            public void onClick(View arg0) {
                // Closing registration screen
                // Switching to Login Screen/closing register screen
                finish();
            }
        });
    }
    public void onSignUpClick(View v){
        if(v.getId() == R.id.btn_Register)
        {
            EditText name = (EditText)findViewById(R.id.TFname);
            EditText email = (EditText)findViewById(R.id.TFemail);
            EditText pass1 = (EditText)findViewById(R.id.TFpass1);
            EditText pass2 = (EditText)findViewById(R.id.TFpass2);

            String namestr = name.getText().toString();
            String emailstr = name.getText().toString();
            String pass1str = name.getText().toString();
            String pass2str = name.getText().toString();

            if(!pass1str.equals(pass2str))
            {
                //popup msg:
                Toast tpass = Toast.makeText(signup.this, "passwords don't match", Toast.LENGTH_LONG);
                tpass.show();
            }
            else
            {
                //insert the details in DB:
                Contacts c = new Contacts();
                c.setName(namestr);
                c.setEmail(emailstr);
                c.setPass(pass1str);

                helper.insertContact(c);
            }

        }
    }

}