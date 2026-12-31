package com.joker.coolmall.core.model.common

import kotlinx.serialization.KSerializer
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder

/**
 * 兼容整型与小数（如 1200.0000）的 Int 序列化器，用于本地 nopCommerce 后端调试
 */
object DecimalTolerantIntSerializer : KSerializer<Int> {
    override val descriptor: SerialDescriptor =
        PrimitiveSerialDescriptor("DecimalTolerantInt", PrimitiveKind.DOUBLE)

    override fun deserialize(decoder: Decoder): Int = decoder.decodeDouble().toInt()

    override fun serialize(encoder: Encoder, value: Int) = encoder.encodeInt(value)
}
