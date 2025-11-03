package com.codegnan.iostreams;

import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class BufferedOutputStreamExample {

	public static void main(String[] args) {
		String filePath="jfs41bos.txt";
		String content="java programming was developed by james golsing in 1995.\n"
				+"it is most powerful programming ;language.\n"
				+"wirte once run anywhere.\n"
				+"memory cleanup";
		try(BufferedOutputStream bos=new BufferedOutputStream(new FileOutputStream(filePath))){
			byte[]data=content.getBytes();
			bos.write(data);
			System.out.println("Data written to a file succesfully.");
		}catch(IOException e) {
			e.printStackTrace();
			
		}

	}

}
