package com.example.tictactoe5;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;

import java.net.PortUnreachableException;

public class Cell {
    private int xMouse;
    private  int yMouse;//
    private int xcell,ycell;
    private int oval =1;
    private  int xVal = 2;
    private  int empty = 0;
    private  int val;
    private int cellwidth;
    Bitmap pictureX, pictureO;
    private Paint p;

    public Cell(int xcell, int ycell, int callwidth, Bitmap pictureX, Bitmap pictureO) {
        this.xMouse = xMouse;
        this.p = new Paint();
        this.yMouse = yMouse;
        this.val = val;
        this.cellwidth = callwidth;
        this.pictureX = pictureX;
        this.pictureO = pictureO;
    }

    public void Draw(Canvas canvas)
    {
        p.setStrokeWidth(15);
        p.setStyle(Paint.Style.STROKE);
        canvas.drawRect(xcell,ycell, xcell+cellwidth, ycell+cellwidth, p);
        if(val == xVal)
        {
            canvas.drawBitmap(pictureX, xcell + 10, ycell+10, null);
        }
        if(val == oval)
        {
            canvas.drawBitmap(pictureO, xcell + 10, ycell+10, null);
        }

    }

    public  boolean setVal(int val)
    {
        if(this.val == empty)
        {
            this.val = val;
            return true;
        }
        return  false;
    }

    public int getVal()
    {
        return  val;
    }
    public boolean IsEmpty()
    {
        return this.val == empty;
    }
}
