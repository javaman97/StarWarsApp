package com.aman.starwarsapp.di

import android.content.Context
import com.aman.starwarsapp.data.local.StarWarsDataStore
import com.aman.starwarsapp.data.network.StarWarsDataSource
import com.aman.starwarsapp.data.repository.StarWarsRepositoryImpl
import com.aman.starwarsapp.domain.repository.StarWarsRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Converter
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

companion object {

    @Singleton
    @Provides
    fun providesBaseUrl():String {
        return "https://swapi.dev/api/"
    }

    @Singleton
    @Provides
    fun providesConverterFactory():Converter.Factory {
        return GsonConverterFactory.create()
    }

    @Singleton
    @Provides
    fun providesOkHttpClient(): OkHttpClient = OkHttpClient.Builder()
    .connectTimeout(10, TimeUnit.SECONDS)
        .writeTimeout(10, TimeUnit.SECONDS)
        .readTimeout(10, TimeUnit.SECONDS)
        .build()


    @Singleton
    @Provides
    fun provideRetrofit(
        baseUrl:String,
        converterFactory: Converter.Factory,
        okHttpClient: OkHttpClient
    ): Retrofit {

        val retrofit = Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(okHttpClient)
            .addConverterFactory(converterFactory)
        return retrofit.build()
    }

    @Singleton
    @Provides
    fun providesStarWarsDataSource(retrofit: Retrofit): StarWarsDataSource =
        retrofit.create(StarWarsDataSource::class.java)

    @Singleton
    @Provides
    fun providesStarWarsDataStore(@ApplicationContext context: Context): StarWarsDataStore =
        StarWarsDataStore.createDatabase(context)


}
    @Singleton
    @Binds
    abstract fun providesStarWarsRepository(repoImpl: StarWarsRepositoryImpl): StarWarsRepository


}