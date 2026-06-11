package com.app.diary.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.app.diary.bean.user;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class UserSql extends SQLiteOpenHelper {
    public static final String DB_NAME = "user.db";//数据库的名称
    public static final String create_user = "create table users(name varchar(32),password varchar(32))";
    public UserSql(@Nullable Context context) {
        super(context, DB_NAME, null, 1);
    }



    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        sqLiteDatabase.execSQL(create_user);
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {

    }
    //注册
    public long register(user u){
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("name",u.getUser_name());
        cv.put("password",u.getUser_password());
        long users = db.insert("users",null,cv);
        return users;
    }
    //查找
    public boolean login(String name,String password){
        SQLiteDatabase db = getWritableDatabase();
        boolean result = false;
        /*sele*/
        Cursor users = db.query("users",null,"name like ?",new String[]{name},null,null,null);
        if(users!=null){
            while(users.moveToNext()){
                String password1 = users.getString(1);
                result = password1.equals(password);
                return result;
            }

        }
        return false;
    }
}
