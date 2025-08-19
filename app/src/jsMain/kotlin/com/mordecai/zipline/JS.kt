package com.mordecai.zipline

import app.cash.zipline.Zipline

private val zipline by lazy { Zipline.get() }

@OptIn(ExperimentalJsExport::class)
@JsExport
fun main() {
  val worldClockHost = zipline.take<LogService>("LogService")
  console.info("hello asdjkasjdasdsasakhdsakjdhaasdasdsa ${worldClockHost}")
  worldClockHost.log("hello, from js ~")
}