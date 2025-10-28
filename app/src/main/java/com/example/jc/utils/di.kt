package com.example.jc.utils

import androidx.room.Room
import com.example.jc.data.AppDatabase
import com.example.jc.data.ContactRepository
import com.example.jc.data.ContactRepositoryImpl
import com.example.jc.data.convertor.ContactDbConvertor
import com.example.jc.data.dao.ContactDao
import com.example.jc.data.sharedPreferences.SharedPreferences
import com.example.jc.data.sharedPreferences.SharedPreferencesImpl
import com.example.jc.domain.ContactInteractor
import com.example.jc.domain.ContactInteractorImpl
import com.example.jc.ui.view_model.HomeViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val databaseModule = module {
    single<AppDatabase> {
        Room.databaseBuilder(
            androidContext(),
            AppDatabase::class.java,
            "app_database"
        )
            .fallbackToDestructiveMigration()
            .build()
    }
    single<ContactDao> {
        get<AppDatabase>().contactDao()
    }
}

val dataModule = module {
    factory<SharedPreferences> { SharedPreferencesImpl(get()) }
    factory { ContactDbConvertor() }
    factory<ContactRepository> { ContactRepositoryImpl(get(), get()) }
}

val domainModule = module {
    factory<ContactInteractor> { ContactInteractorImpl(get()) }
}

val uiModule = module {
    viewModel { HomeViewModel(get()) }
}