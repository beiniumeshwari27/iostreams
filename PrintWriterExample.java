package com.codegnan.iostreams;

import java.io.IOException;
import java.io.PrintWriter;

public class PrintWriterExample {

	public static void main(String[] args) {
		try(PrintWriter out=new PrintWriter("output.txt")){
			out.println("hellojava");
			out.print("hai");
			out.print(10);
			out.println("a");
			out.print(false);
			out.println(97);
			System.out.println("data written to a file successfully");
		}catch(IOException e) {
			e.printStackTrace();
		
			
		}

	}

}
