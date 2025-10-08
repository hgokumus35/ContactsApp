package com.hgokumus.contactsapp.core.extensions

fun Int?.safeGet() : Int {
    return this ?: 0
}

fun Long?.safeGet() : Long {
    return this ?: 0L
}

fun Float?.safeGet() : Float {
    return this ?: 0f
}

fun Double?.safeGet() : Double {
    return this ?: 0.0
}

fun String?.safeGet() : String {
    return this ?: ""
}

fun Boolean?.safeGet() : Boolean {
    return this ?: false
}