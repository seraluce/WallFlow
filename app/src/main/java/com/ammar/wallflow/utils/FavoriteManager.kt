package com.ammar.wallflow.utils

import android.content.Context
import com.ammar.wallflow.data.repository.FavoritesRepository
import com.ammar.wallflow.model.Wallpaper
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FavoriteManager @Inject constructor(
    private val favoritesRepository: FavoritesRepository,
    private val downloadManager: DownloadManager,
    @ApplicationContext private val context: Context,
) {
    suspend fun toggleFavorite(wallpaper: Wallpaper) {
        val added = favoritesRepository.toggleFavorite(
            sourceId = wallpaper.id,
            source = wallpaper.source,
        )
        if (added) {
            downloadManager.requestFavoriteDownload(context, wallpaper)
        }
    }
}
