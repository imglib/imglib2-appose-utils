[![Build Status](https://github.com/imglib/imglib2-appose-utils/actions/workflows/build.yml/badge.svg)](https://github.com/imglib/imglib2-appose-utils/actions/workflows/build.yml)

# ImgLib2 Appose Utils

[Appose](https://github.com/apposed/appose) is a library for interprocess cooperation with shared memory.

This project houses utility code for building tools that run in resident Appose worker processes:

- `net.imglib2.appose.utils.SharedWorkerPool` shares environments and resident worker processes across a JVM:
  environments are built once per name, worker processes are refcounted and released after idling a few minutes.
- `net.imglib2.appose.utils.ToolSpec` describes a Python tool as data: an environment, an init script and a run script.
- `net.imglib2.appose.utils.ResidentTool` runs such a tool in a warm, shared worker process, exchanging images
  through named shared-memory buffers: the input is reused across runs, the outputs are copied out and their
  blocks are freed right after.
- `net.imglib2.appose.utils.AxisInfo` describes which dimensions of an image are the X, Y, Z, channel and time axes.
