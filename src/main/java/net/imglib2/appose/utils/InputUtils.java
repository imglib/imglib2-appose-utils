/*-
 * #%L
 * ImgLib2: a general-purpose, multidimensional image processing library.
 * %%
 * Copyright (C) 2026 Jean-Yves Tinevez.
 * %%
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 * 
 * 1. Redistributions of source code must retain the above copyright notice,
 *    this list of conditions and the following disclaimer.
 * 2. Redistributions in binary form must reproduce the above copyright notice,
 *    this list of conditions and the following disclaimer in the documentation
 *    and/or other materials provided with the distribution.
 * 
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
 * AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE
 * IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
 * ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT HOLDERS OR CONTRIBUTORS BE
 * LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR
 * CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF
 * SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS
 * INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN
 * CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE)
 * ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE, EVEN IF ADVISED OF THE
 * POSSIBILITY OF SUCH DAMAGE.
 * #L%
 */
package net.imglib2.appose.utils;

import java.util.ArrayList;
import java.util.List;

import net.imglib2.RandomAccessibleInterval;
import net.imglib2.view.Views;

/**
 * Some utility methods for input handling.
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
