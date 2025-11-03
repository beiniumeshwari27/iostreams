package com.codegnan.iostreams;

import java.io.FileInputStream;
import java.io.IOException;

public class FileInputStreamExample {

	public static void main(String[] args) {
		String filepath="jfs41fos.txt";
		try(FileInputStream fis=new FileInputStream(filepath)){
			int byteData;
			while((byteData=fis.read())!=-1) {
				System.out.println((char)(byteData));
			}
		}catch(IOException e) {
			e.printStackTrace();
		}

	}

}
