/**
 * Экран истории треков.
 *
 * Данный фрагмент выступает в роли "моста" (адаптера) между классическим View-миром (Fragment)
 * и новым декларативным UI (Jetpack Compose).
 *
 * Мы используем ComposeView для поэтапной миграции: логика навигации остается на Fragment,
 * а отрисовка списка делегируется в Composable-функцию TracksScreen.
 */
package com.example.gpstracker.presentation.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.platform.ComposeView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.gpstracker.presentation.compose.screens.TracksScreen
import com.example.gpstracker.presentation.utils.openFragment
import com.example.gpstracker.presentation.viewModels.MainViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class TracksFragment : Fragment() {
    private val viewModel: MainViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        //Возвращаем ComposeView вместо инфлейта старого XML (TracksBinding)
        return ComposeView(requireContext()).apply {
            setContent {
                // Используем стандартную тему Material 3
                MaterialTheme {
                    // Подписываемся на Flow (так как getTracksUseCase() возвращает Flow)
                    // initialValue = emptyList() нужен, чтобы при первом рендере не было null
                    val tracks = viewModel.tracks.collectAsStateWithLifecycle(
                        initialValue = emptyList()
                    ).value

                    TracksScreen(
                        tracks = tracks,
                        onItemClick = { track -> openViewTrackFrag(track.id) },
                        onDeleteClick = { track ->
                            track.id?.let { id ->
                                viewModel.deleteTrack(id)
                            }
                        }
                    )
                }
            }
        }
    }
    private fun openViewTrackFrag(trackId: Int?) {
        // Передаем id трека через Bundle
        val fragment = ViewTrackFragment.newInstance(trackId)
        openFragment(fragment)
    }

    companion object {
        @JvmStatic
        fun newInstance() = TracksFragment()
    }
}