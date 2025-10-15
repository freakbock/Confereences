package com.example.conference.di

import com.example.conference.data.api.ConferenceApiService
import com.example.conference.data.api.ConferenceApiServiceImpl
import com.example.conference.data.api.createHttpClient
import com.example.conference.data.repository.ConferenceRepository
import com.example.conference.data.repository.ConferenceRepositoryImpl
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    // HTTP Client
    single { createHttpClient() }
    
    // API Service
    single<ConferenceApiService> { ConferenceApiServiceImpl(get()) }
    
    // Repository
    single<ConferenceRepository> { ConferenceRepositoryImpl(get()) }
    
    // ViewModels
    viewModel { com.example.conference.ui.viewmodel.ConferenceViewModel(get()) }
}
