package com.hgokumus.contactsapp.di

import com.hgokumus.contactsapp.utils.API_KEY
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.Interceptor
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object InterceptorModule {

    @Singleton
    @Provides
    fun provideDefaultHeaderInterceptor() : Interceptor {
        return Interceptor {
            val requestBuilder = it
                .request()
                .newBuilder()
                .header("accept", "text/plain")
                .addHeader("ApiKey", API_KEY)

            it.proceed(requestBuilder.build())
        }
    }
}