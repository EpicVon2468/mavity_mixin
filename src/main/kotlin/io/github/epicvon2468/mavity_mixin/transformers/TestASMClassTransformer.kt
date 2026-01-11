package io.github.epicvon2468.mavity_mixin.transformers

import io.github.epicvon2468.mavity_mixin.PreMain
import io.github.epicvon2468.mavity_mixin.visitors.TestVisitor

import org.objectweb.asm.ClassReader
import org.objectweb.asm.ClassWriter

import java.io.File

import java.lang.instrument.ClassDefinition
import java.lang.instrument.ClassFileTransformer
import java.security.ProtectionDomain

data class TestASMClassTransformer(@JvmField val preMain: PreMain) : ClassFileTransformer {

	init {
		preMain.inst.addTransformer(this, true)
	}

	var hasSeen: Boolean = false

	override fun transform(
		module: Module,
		loader: ClassLoader?,
		className: String,
		classBeingRedefined: Class<*>,
		protectionDomain: ProtectionDomain,
		classfileBuffer: ByteArray
	): ByteArray? {
		println("called")
		if (className != "com/example/test_target/Main") return null
		val reader = ClassReader(classfileBuffer)
		val writer = ClassWriter(reader, 0)
		reader.accept(TestVisitor(writer, "testField"), 0)
//		if (!hasSeen) {
			val bytes: ByteArray = writer.toByteArray()
			File("").absoluteFile.resolve("com/example/test_target/Main.class").let {
				it.parentFile.mkdirs()
				it.writeBytes(bytes)
			}
			//preMain.inst.redefineClasses(ClassDefinition(classBeingRedefined, bytes))
//			hasSeen = true
			return bytes
//		}
//		return writer.toByteArray()
	}
}