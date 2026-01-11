package io.github.epicvon2468.mavity_mixin.transformers

import io.github.epicvon2468.mavity_mixin.PreMain

import javassist.ClassPool
import javassist.CtClass
import javassist.CtMethod

import java.lang.instrument.ClassFileTransformer
import java.security.ProtectionDomain

data class TestClassTransformer(@JvmField val preMain: PreMain) : ClassFileTransformer {

	init {
		preMain.inst.addTransformer(this, true)
	}

	override fun transform(
		loader: ClassLoader?,
		className: String,
		classBeingRedefined: Class<*>,
		protectionDomain: ProtectionDomain,
		classfileBuffer: ByteArray
	): ByteArray? {
		println("Transforming class: '$className'!")
		if (className != "com/example/test_target/Main") return classfileBuffer
		try {
			val pool: ClassPool = ClassPool.getDefault()
			val `class`: CtClass = pool.get("com.example.test_target.Main")
			val method: CtMethod = `class`.getDeclaredMethod("main")
			method.insertAt(7, "IO.println(\"Injected!\");")

			try {
				return `class`.toBytecode()
			} finally {
				`class`.detach()
			}
		} catch (e: Exception) {
			println("Failed to transform class: '$className'!")
			throw e
		}
	}
}