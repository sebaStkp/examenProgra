package com.example.seba.di

import com.example.seba.R
import com.example.seba.core.database.AppDatabase
import com.example.seba.features.dollar.data.datasource.DollarLocalDataSource
import com.example.seba.features.dollar.data.repository.DollarRepository
import com.example.seba.features.dollar.data.datasource.RealTimeRemoteDataSource
import com.example.seba.features.dollar.domain.repository.IDollarRepository
import com.example.seba.features.dollar.domain.usecase.FetchDollarUseCase
import com.example.seba.features.dollar.presentation.DollarViewModel
import com.example.seba.features.github.data.api.GithubService
import com.example.seba.features.github.data.datasource.GithubRemoteDataSource
import com.example.seba.features.github.data.repository.GithubRepository
import com.example.seba.features.github.domain.repository.IGithubRepository
import com.example.seba.features.github.domain.usecase.FindByNickNameUseCase
import com.example.seba.features.github.presentation.GithubViewModel
import com.example.seba.features.movie.data.api.MovieService
import com.example.seba.features.movie.data.datasource.MovieLocalDataSource
import com.example.seba.features.movie.data.datasource.MovieRemoteDataSource
import com.example.seba.features.movie.data.repository.MovieRepository
import com.example.seba.features.movie.domain.repository.IMoviesRepository
import com.example.seba.features.movie.domain.usecase.FetchPopularMoviesUseCase
import com.example.seba.features.movie.domain.usecase.LikeMovieUseCase
import com.example.seba.features.movie.presentation.PopularMoviesViewModel
import com.example.seba.features.profile.aplication.ProfileViewModel
import com.example.seba.features.profile.data.repository.ProfileRepository
import com.example.seba.features.profile.domain.repository.IProfileRepository
import com.example.seba.features.profile.domain.usecase.GetProfileUseCase
import okhttp3.OkHttpClient
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.core.qualifier.named
import org.koin.android.ext.koin.androidApplication

import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object NetworkConstants {
    const val RETROFIT_GITHUB = "RetrofitGithub"
    const val GITHUB_BASE_URL = "https://api.github.com/"
    const val RETROFIT_MOVIE = "RetrofitMovie"
    const val MOVIE_BASE_URL = "https://api.themoviedb.org/"
}
val appModule = module {

    single { AppDatabase.getDatabase(get()) }
    single { get<AppDatabase>().dollarDao() }
    single { get<AppDatabase>().movieDao() }

    // OkHttpClient
    single {
        OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()
    }

    // Retrofit Github
    single(named(NetworkConstants.RETROFIT_GITHUB)) {
        Retrofit.Builder()
            .baseUrl(NetworkConstants.GITHUB_BASE_URL)
            .client(get())
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

// Retrofit Movie
    single(named(NetworkConstants.RETROFIT_MOVIE)) {
        Retrofit.Builder()
            .baseUrl(NetworkConstants.MOVIE_BASE_URL)
            .client(get())
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }


    // GithubService
    single<GithubService> {// cuando alguien llame el github service tu me devuelvas la creacion del servicio
        get<Retrofit>(named(NetworkConstants.RETROFIT_GITHUB)).create(GithubService::class.java)
    }
    single{ GithubRemoteDataSource(get()) }
    single<IGithubRepository>{ GithubRepository(get()) } // devuelve una unica instancia (singleton)
    factory { FindByNickNameUseCase(get()) } // crea instancia factory cada que alguien necesita
    viewModel { GithubViewModel(get(), get()) } // registra view model


    single<IProfileRepository>{ ProfileRepository() } // devuelve una unica instancia (singleton)
    factory { GetProfileUseCase(get()) } // crea instancia factory cada que alguien necesita
    viewModel { ProfileViewModel(get()) } // registra view model

    // Movies

    single(named("apiKey")) {
        androidApplication().getString(R.string.api_key)
    }

    single<MovieService> {
        get<Retrofit>(named(NetworkConstants.RETROFIT_MOVIE)).create(MovieService::class.java)
    }
    single { MovieRemoteDataSource(get(), get(named("apiKey"))) }
    single<IMoviesRepository> { MovieRepository(get()) }
    factory { FetchPopularMoviesUseCase(get()) }
    factory { LikeMovieUseCase(get()) }

    single { MovieLocalDataSource(get()) } // recibe IMovieDao
    viewModel{ PopularMoviesViewModel(get(), get(), get()) }



    // dollar
    single { RealTimeRemoteDataSource() }
    single { DollarLocalDataSource(get()) }
    single<IDollarRepository> { DollarRepository(get(), get()) }
    factory { FetchDollarUseCase(get()) }
    viewModel{ DollarViewModel(get()) }
}