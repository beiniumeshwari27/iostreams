package com.codegnan.iostreams;

import java.io.FileOutputStream;
import java.io.IOException;

public class FileOutputStreamExample {

	public static void main(String[] args) {
		String filePath="jfs41fos.txt";
		String content="hello JFS42 batch.\n"
				+"java programming is very easy.\n"
				+"when it?.\n" 
				+"you makes practice";
		try(FileOutputStream fos=new FileOutputStream(filePath)){
			byte[] data=content.getBytes();
			fos.write(data);
			System.out.println("file create and data succefully writen to file ");	
		}catch(IOException e) {
			e.printStackTrace();
		}

	}

}
