package com.app.diary.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.widget.Toolbar;

import com.app.diary.R;
import com.app.diary.db.UserSql;
import com.app.diary.utils.AppUtils;
import com.app.diary.bean.user;

/**
 * 主页面
 */
public class MainActivity extends BaseActivity {

    private EditText name;

    private EditText pass;

    private Button login;

    private Button roll;

    private String str_name;
    private String str_pass;
    private UserSql usersql;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_logid);
        usersql = new UserSql(this);


        name = findViewById(R.id.name);
        pass = findViewById(R.id.pass);
        login = findViewById(R.id.button);
        roll = findViewById(R.id.button2);


        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                str_name = name.getText().toString();
                str_pass = pass.getText().toString();
                if (usersql.login(str_name,str_pass)) {
                    Toast.makeText(MainActivity.this,"登陆成功",Toast.LENGTH_LONG).show();
                    Intent intent = new Intent(MainActivity.this,indexActivity.class);
                    startActivity(intent);
                }else{
                    Toast.makeText(MainActivity.this,"账号或者密码错误",Toast.LENGTH_LONG).show();
                }
            }
        });

        roll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                str_name = name.getText().toString();
                str_pass = pass.getText().toString();

                if(str_name.length()<3){
                    Toast.makeText(MainActivity.this,"用户名不能少于三位",Toast.LENGTH_LONG).show();
                }else if(str_pass.length()<6){
                    Toast.makeText(MainActivity.this,"密码不能少于六位",Toast.LENGTH_LONG).show();
                } else {
                    user u = new user(str_name,str_pass);
                    usersql.register(u);
                    Toast.makeText(MainActivity.this,"注册成功",Toast.LENGTH_LONG).show();
                    Intent intent = new Intent(MainActivity.this,indexActivity.class);
                    startActivity(intent);

                }
            }
        });
    }




}