package com.harish.mediaplayer.data.settings

import android.content.Context
import com.harish.mediaplayer.domain.model.SortOrder
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Remembers the song sort you picked (Date modified / Name A–Z / Name Z–A) on the phone,
 * so leaving a folder, closing the app or restarting the phone keeps the same order.
 */
@Singleton
class SortRepository @Inject constructor(
    @ApplicationContext context: Context
) {
    private val prefs = context.getSharedPreferences("settings", Context.MODE_PRIVATE)

    private val _songSort = MutableStateFlow(read())
    val songSort: StateFlow<SortOrder> = _songSort.asStateFlow()

    fun setSongSort(order: SortOrder) {
        prefs.edit().putString(KEY_SONG_SORT, order.name).apply()
        _songSort.value = order
    }

    private fun read(): SortOrder =
        SortOrder.entries.firstOrNull { it.name == prefs.getString(KEY_SONG_SORT, null) } ?: SortOrder.DATE_MODIFIED

    private companion object {
        const val KEY_SONG_SORT = "song_sort"
    }
}
