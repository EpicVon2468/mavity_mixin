@file:JvmName("PreMain")
package io.github.epicvon2468.mavity_mixin

import io.github.epicvon2468.mavity_mixin.transformers.TestASMClassTransformer
import io.github.epicvon2468.mavity_mixin.transformers.TestClassTransformer
import io.github.epicvon2468.mavity_mixin.visitors.TestVisitor

import org.objectweb.asm.ClassReader
import org.objectweb.asm.ClassWriter

import java.lang.instrument.ClassDefinition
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
			println(inst.isRedefineClassesSupported)
			println(inst.isRetransformClassesSupported)
			println(inst.isNativeMethodPrefixSupported)
			//TestClassTransformer(preMain)
			//TestASMClassTransformer(preMain)
			//redefineMain(preMain)
			// Class.forName("com.example.test_target.Main", false, preMain.javaClass.classLoader)
			//inst.retransformClasses(Class.forName("com.example.test_target.Main"))
		}

		fun redefineMain(preMain: PreMain) {
			val reader = ClassReader("com.example.test_target.Main")
			val writer = ClassWriter(reader, 0)
			reader.accept(TestVisitor(writer, "testField"), 0)
			val `class`: Class<*> = Class.forName("com.example.test_target.Main")
			preMain.inst.redefineClasses(
				ClassDefinition(
					`class`,
					writer.toByteArray()
				)
			)
			println("redefined!")
		}
	}
}