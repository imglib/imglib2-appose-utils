package net.imglib2.appose.utils;

public class DemoCudaDetect
{
	public static void main( final String[] args )
	{

		System.out.println( "On my OS which is: " + Utils.getOperatingSystem() );
		System.out.println( "CUDA is: " + Utils.getCudaVersion() );
	}

}
