package br.com.cryptoapp.Crypto


import android.content.Context
import android.util.Base64
import kotlin.text.toByte


class SecureStorage(context: Context) {

    private val perfs = context.getSharedPreferences("secure_prefs", Context.MODE_PRIVATE)
    private val crypto = CryptoManager()


    fun save(key : String,value : String){
        val (cipherText , iv ) = crypto.encrypt(value)

        val combined = iv.size.toByte().let { byteArrayOf(it) } + iv + cipherText

        val enconded = Base64.encodeToString(combined,Base64.DEFAULT)

        perfs.edit().putString(key,enconded).apply()
    }


    fun read(key: String) : String?{
        val encoded = perfs.getString(key,null) ?: null
        val decoded = Base64.decode(encoded,Base64.DEFAULT)

        val ivSize =  decoded[0].toInt()
        val iv = decoded.copyOfRange(1,1 + ivSize)
        val cipherText =  decoded.copyOfRange(1 + ivSize,decoded.size)

        return crypto.decrypt(cipherText,iv)
    }

    fun clean(key: String) {
        perfs.edit().remove(key).apply()
    }
}