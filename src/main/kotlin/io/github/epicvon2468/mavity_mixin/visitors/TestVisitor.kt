package io.github.epicvon2468.mavity_mixin.visitors

import org.objectweb.asm.ClassVisitor
import org.objectweb.asm.ClassWriter
import org.objectweb.asm.FieldVisitor
import org.objectweb.asm.Opcodes

class TestVisitor(val writer: ClassWriter, val fieldName: String) : ClassVisitor(Opcodes.ASM9, writer) {

	var done: Boolean = false

	override fun visitField(
		access: Int,
		name: String,
		descriptor: String,
		signature: String?,
		value: Any?
	): FieldVisitor? {
		var value = value
		if (name == fieldName) {
			done = true
			println("huh? $name, $value, $descriptor")
			value = 1
		}
		return super.visitField(access, name, descriptor, signature, value)
	}

	override fun visitEnd() {
		if (!done) {
			val fieldVisitor: FieldVisitor? = writer.visitField(
				/*access =*/ Opcodes.ACC_PUBLIC or Opcodes.ACC_STATIC or Opcodes.ACC_FINAL,
				/*name =*/ fieldName,
				/*descriptor =*/ "I",
				/*signature =*/ null,
				/*value =*/ 1
			)
			fieldVisitor?.visitEnd()
		}
		super.visitEnd()
	}

	init {
		ClassWriter(0)
	}
}