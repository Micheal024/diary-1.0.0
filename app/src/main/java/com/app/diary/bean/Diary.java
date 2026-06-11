package com.app.diary.bean;

import java.util.Date;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.EditText;
import android.widget.ImageView;

/**
 * 日记
 */
public class Diary extends BaseBean {



    private Long id;//主键
    private Date date;//日期
    private String weather;//天气
    private String title;//标题
    private String content; //内容

    private String pcontent;
    private Date createTime;//创建时间
    private Date updateTime;//修改时间

    private EditText contentEditText;
    private ImageView imageView;

    // 构造方法用于初始化 EditText 和 ImageView
    public Diary(EditText contentEditText, ImageView imageView) {
        this.contentEditText = contentEditText;
        this.imageView = imageView;
    }

    public Diary() {

    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getWeather() {
        return weather;
    }

    public void setWeather(String weather) {
        this.weather = weather;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getPcontent() {

        return pcontent; };

    //public  void setPcontent(String pcontent) {this.pcontent=pcontent;} ;

//    public String getPcontent(byte[] byteArray) {
//        pcontent.getBytes()
//        return pcontent; };

    public CharSequence getPcontentAsBitmap() {
        // 假设 pcontent 是一个 byte[] 类型的变量，存储了图片数据
        byte[] byteArray = getPcontent().getBytes(); // 获取图片数据的字节数组

        // 使用 BitmapFactory 将字节数组解码为 Bitmap 对象
        Bitmap bitmap = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);

        return bitmap.toString();
    }




    public void setPcontent(byte[] byteArray) {
        if (byteArray != null) {
            // 如果有图片数据，则解码为Bitmap对象并显示在ImageView中
            this.pcontent = new String(byteArray); // 使用平台默认的字符集解码
        } else {
            // 如果没有图片数据，可以根据需求处理，例如清空 ImageView 的显示
            this.pcontent=pcontent;
        }
    }
    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }



    }

