package com.hgokumus.contactsapp.presentation.common

import com.hgokumus.contactsapp.utils.NetworkError
import com.hgokumus.contactsapp.utils.Result

abstract class BaseApiUseCase<Model, Param> {
    protected abstract suspend fun execute(param: Param) : Result<Model, NetworkError>
}