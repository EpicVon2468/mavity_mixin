@file:JvmName("PreMain")
package io.github.epicvon2468.mavity_mixin

import io.github.epicvon2468.mavity_mixin.transformers.TestClassTransformer

import java.lang.instrument.Instrumentation

// https://github.com/cirosantilli/java-cheat/tree/master/instrument
// https://docs.oracle.com/en/java/javase/25/docs/api/java.instrument/java/lang/instrument/package-summary.html
// https://www.baeldung.com/java-instrumentation
data class PreMain(@JvmField val agentArgs: String?, @JvmField val inst: Instrumentation) {

	companion object {

		@JvmStatic
		fun premain(agentArgs: String?, inst: Instrumentation) {
			println("Hello, premain!")
			val preMain = PreMain(agentArgs, inst)
			TestClassTransformer(preMain)
			inst.retransformClasses(Class.forName("com.example.test_target.Main"))
		}
	}
}