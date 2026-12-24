package net.imglib2.appose.utils;

import java.util.ArrayList;
import java.util.List;

import net.imglib2.RandomAccessibleInterval;
import net.imglib2.view.Views;

/**
 * Soem utility methods for input handling.
 */
public final class InputUtils
{

	/**
	 * Returns a view of the input image that contains only the requested
	 * channels.
	 * <p>
	 * If the input image has no channel axis, it is returned as-is. If a
	 * channel index is negative, it is ignored.
	 * 
	 * @param <T>
	 *            the pixel type of the input image.
	 * @param input
	 *            the input image.
	 * @param axisInfo
	 *            the AxisInfo of the input image, used to derive the axis
	 *            indices.
	 * @param channels
	 *            the channel indices to extract, 0-based. If a channel index is
	 *            negative, it is ignored. If the array is empty, the input
	 *            image is returned as-is.
	 * @return a view of the input image that contains only the requested
	 *         channels. The axis order is preserved.
	 */
	public static < T > RandomAccessibleInterval< T > extractChannels( final RandomAccessibleInterval< T > input, final AxisInfo axisInfo, final int[] channels )
	{
		if ( axisInfo.c() < 0 || channels.length == 0 )
			return input;

		final long nChannels = axisInfo.nChannels( input );
		final List< RandomAccessibleInterval< T > > slices = new ArrayList<>();
		for ( final int c : channels )
		{
			if ( c >= nChannels )
				throw new IllegalArgumentException( "Channel index " + c + " is out of bounds for input image with " + nChannels + " channels." );
			if ( c >= 0 )
				slices.add( Views.hyperSlice( input, axisInfo.c(), c ) );
		}
		final RandomAccessibleInterval< T > stack = Views.stack( slices );

		final int nDims = input.numDimensions();
		if ( axisInfo.c() == nDims - 1 )
			return stack; // no need to reorder.

		return Views.moveAxis( stack, nDims - 1, axisInfo.c() );
	}

}
