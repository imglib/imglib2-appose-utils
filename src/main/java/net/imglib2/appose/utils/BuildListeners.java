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

import org.apposed.appose.BuildListener;

public class BuildListeners
{

	public static final BuildListener STD = new BuildListener()
	{

		@Override
		public void buildStarted( final String envName )
		{
			System.out.println( "[" + envName + "] Build started" );
		}

		@Override
		public void buildProgress( final String envName, final String title, final long current, final long maximum )
		{
			System.out.println( "[" + envName + "] " + title + " (" + current + "/" + maximum + ")" );
		}

		@Override
		public void buildOutput( final String envName, final String text )
		{
			System.out.println( "[" + envName + "] " + text );
		}

		@Override
		public void buildError( final String envName, final String text )
		{
			if ( text != null && text.contains( "The" ) && text.contains( "environment has been installed." ) )
			{
				buildOutput( envName, "Environment is ready." );
				return;
			}
			System.err.println( "[" + envName + "] ERROR: " + text );
		}

		@Override
		public void buildFinished( final String envName, final Throwable error )
		{
			if ( error == null )
				System.out.println( "[" + envName + "] Build finished" );
			else
			{
				System.err.println( "[" + envName + "] Build finished with error: " + error.getMessage() );
				error.printStackTrace();
			}
		}
	};

	private BuildListeners()
	{}
}
