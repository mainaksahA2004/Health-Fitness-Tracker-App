package com.example.healthfitnesstrackerapp;


import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;


import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;


import com.example.healthfitnesstrackerapp.database.DatabaseHelper;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Task;

import com.google.android.material.button.MaterialButton;

import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.GoogleAuthProvider;



public class RegisterActivity extends AppCompatActivity {


    EditText etName, etEmail, etPassword, etConfirmPassword;

    Button btnRegister;

    MaterialButton btnGoogleSignUp;

    TextView tvLogin;

    CheckBox cbTerms;



    DatabaseHelper databaseHelper;


    FirebaseAuth firebaseAuth;

    @SuppressWarnings("deprecation")
    GoogleSignInClient googleSignInClient;


    private static final int RC_SIGN_IN = 100;



    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_register);



        // SQLite Database

        databaseHelper = new DatabaseHelper(this);



        // Firebase

        firebaseAuth = FirebaseAuth.getInstance();



        // Google Sign In Setup

        GoogleSignInOptions gso =

                new GoogleSignInOptions.Builder(
                        GoogleSignInOptions.DEFAULT_SIGN_IN)

                        .requestIdToken(
                                getString(R.string.default_web_client_id)
                        )

                        .requestEmail()

                        .build();


        //noinspection deprecation
        googleSignInClient =
                GoogleSignIn.getClient(
                        this,
                        gso
                );




        // Initialize Views


        etName = findViewById(R.id.etName);

        etEmail = findViewById(R.id.etEmail);

        etPassword = findViewById(R.id.etPassword);

        etConfirmPassword =
                findViewById(R.id.etConfirmPassword);



        btnRegister =
                findViewById(R.id.btnRegister);



        btnGoogleSignUp =
                findViewById(R.id.btnGoogleSignUp);



        tvLogin =
                findViewById(R.id.tvLogin);



        cbTerms =
                findViewById(R.id.cbTerms);





        // Normal Registration Button


        btnRegister.setOnClickListener(v -> {


            String name =
                    etName.getText()
                            .toString()
                            .trim();


            String email =
                    etEmail.getText()
                            .toString()
                            .trim();


            String password =
                    etPassword.getText()
                            .toString()
                            .trim();



            String confirmPassword =
                    etConfirmPassword.getText()
                            .toString()
                            .trim();




            if(TextUtils.isEmpty(name)
                    || TextUtils.isEmpty(email)
                    || TextUtils.isEmpty(password)
                    || TextUtils.isEmpty(confirmPassword)){


                Toast.makeText(
                        this,
                        "Please fill all fields",
                        Toast.LENGTH_SHORT
                ).show();


                return;

            }




            if(!cbTerms.isChecked()){


                Toast.makeText(
                        this,
                        "Accept Terms & Conditions",
                        Toast.LENGTH_SHORT
                ).show();


                return;

            }





            if(!password.equals(confirmPassword)){


                Toast.makeText(
                        this,
                        "Password not match",
                        Toast.LENGTH_SHORT
                ).show();


                return;

            }





            if(databaseHelper.checkEmail(email)){


                Toast.makeText(
                        this,
                        "Email already registered",
                        Toast.LENGTH_SHORT
                ).show();



            }

            else{


                boolean insert =
                        databaseHelper.insertUser(
                                name,
                                email,
                                password
                        );



                if(insert){


                    Toast.makeText(
                            this,
                            "Registration Successful",
                            Toast.LENGTH_SHORT
                    ).show();



                    Intent intent =
                            new Intent(
                                    RegisterActivity.this,
                                    LoginActivity.class
                            );


                    startActivity(intent);

                    finish();



                }

                else{


                    Toast.makeText(
                            this,
                            "Registration Failed",
                            Toast.LENGTH_SHORT
                    ).show();


                }


            }



        });







        // Google Sign Up Button


        btnGoogleSignUp.setOnClickListener(v -> {


            Intent signInIntent =
                    googleSignInClient
                            .getSignInIntent();


            //noinspection deprecation
            startActivityForResult(
                    signInIntent,
                    RC_SIGN_IN
            );


        });







        // Go To Login


        tvLogin.setOnClickListener(v -> {


            Intent intent =
                    new Intent(
                            RegisterActivity.this,
                            LoginActivity.class
                    );


            startActivity(intent);


            finish();


        });



    }






    // Google Sign In Result


    @SuppressWarnings("deprecation")
    @Override
    protected void onActivityResult(
            int requestCode,
            int resultCode,
            @Nullable Intent data) {


        super.onActivityResult(
                requestCode,
                resultCode,
                data
        );



        if(requestCode == RC_SIGN_IN){



            Task<GoogleSignInAccount> task =

                    GoogleSignIn
                            .getSignedInAccountFromIntent(data);




            try {



                GoogleSignInAccount account =

                        task.getResult(
                                ApiException.class
                        );



                firebaseAuthWithGoogle(account);



            }

            catch(ApiException e){

                Toast.makeText(
                        this,
                        "Google Sign In Failed: " + e.getStatusCode(),
                        Toast.LENGTH_LONG
                ).show();

            }



        }


    }







    // Firebase Google Authentication


    private void firebaseAuthWithGoogle(
            GoogleSignInAccount account){



        AuthCredential credential =

                GoogleAuthProvider
                        .getCredential(
                                account.getIdToken(),
                                null
                        );





        firebaseAuth
                .signInWithCredential(credential)

                .addOnCompleteListener(this, task -> {



                    if(task.isSuccessful()){



                        Toast.makeText(
                                this,
                                "Google Sign Up Successful",
                                Toast.LENGTH_SHORT
                        ).show();




                        Intent intent =

                                new Intent(
                                        RegisterActivity.this,
                                        HomeActivity.class
                                );



                        startActivity(intent);


                        finish();



                    }

                    else{


                        Toast.makeText(
                                this,
                                "Firebase Authentication Failed",
                                Toast.LENGTH_SHORT
                        ).show();


                    }



                });



    }


}