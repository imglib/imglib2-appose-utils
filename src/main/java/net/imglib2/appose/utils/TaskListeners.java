package net.imglib2.appose.utils;

import java.util.function.Consumer;

import org.apposed.appose.TaskEvent;

public class TaskListeners
{

	public static final Consumer< TaskEvent > STD = event -> {
		if ( event.message != null && !event.message.isEmpty() )
			System.out.println( event.responseType + " - " + event.message );
	};

	public static final Consumer< TaskEvent > VOID = event -> {};

	private TaskListeners()
	{}
}
