package br.com.cryptoapp.Crypto

import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import java.security.KeyStore
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec

class CryptoManager {

    private val keyAlias        = "secure_key"
    private val androidKeyStore = "AndroidKeyStore"
    private val transformation  = "AES/GCM/NoPadding"


    private fun getKey() : SecretKey{
        val keyStore = KeyStore.getInstance(androidKeyStore).apply { load(null) }

        keyStore.getKey(keyAlias,null)?.let { return  it as SecretKey }

        val keyGenerator = KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES,androidKeyStore)

        val spec = KeyGenParameterSpec.Builder(
            keyAlias,
            KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT
        )
            .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
            .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
            .setRandomizedEncryptionRequired(true)
            .build()


        keyGenerator.init(spec)
        return keyGenerator.generateKey()
    }

    fun encrypt(plainText: String) : Pair<ByteArray, ByteArray>{
        val cipher = Cipher.getInstance(transformation)
        cipher.init(Cipher.ENCRYPT_MODE,getKey())

        val  cipherText = cipher.doFinal(plainText.toByteArray(Charsets.UTF_8))
        val iv = cipher.iv

        return Pair(cipherText,iv)

    }
    fun decrypt (cipherText : ByteArray, iv : ByteArray) : String{
        val cipher = Cipher.getInstance(transformation)
        val spec = GCMParameterSpec(128,iv)

        cipher.init(Cipher.DECRYPT_MODE,getKey(),spec)
        val decrypt =  cipher.doFinal(cipherText)

        return String(decrypt, Charsets.UTF_8)

    }
}