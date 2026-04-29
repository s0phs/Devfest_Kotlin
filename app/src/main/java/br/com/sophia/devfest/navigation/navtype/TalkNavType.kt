package br.com.sophia.devfest.navigation.navtype

import android.net.Uri
import android.os.Bundle
import androidx.navigation.NavType
import br.com.sophia.devfest.model.Talk
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

val TalkNavType = object : NavType<Talk>(
    isNullableAllowed = false
) {
    override fun get(
        bundle: Bundle,
        key: String
    ): Talk? {
        return bundle.getString(key)?.let {
            Json.decodeFromString<Talk>(it)
        }
    }

    override fun parseValue(
        value: String
    ): Talk {
        return Json.decodeFromString(
            Uri.decode(value)
        )
    }

    override fun serializeAsValue(
        value: Talk
    ): String {
        return Uri.encode(
            Json.encodeToString(value)
        )
    }

    override fun put(
        bundle: Bundle,
        key: String,
        value: Talk
    ) {
        bundle.putString(
            key,
            Json.encodeToString(value)
        )
    }
}
