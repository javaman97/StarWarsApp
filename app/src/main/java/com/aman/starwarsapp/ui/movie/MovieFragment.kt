package com.aman.starwarsapp.ui.movie

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.lifecycle.flowWithLifecycle
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.paging.LoadState
import androidx.recyclerview.widget.GridLayoutManager
import com.aman.starwarsapp.R
import com.aman.starwarsapp.databinding.FragmentMovieBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MovieFragment : Fragment() {

    private var binding: FragmentMovieBinding? = null
    private val viewModel: MovieViewModel by viewModels()
    private val args by navArgs<MovieFragmentArgs>()

    private val movieAdapter = MovieAdapter()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        // Inflate the layout for this fragment
        return FragmentMovieBinding.inflate(
            inflater,
            container,
            false
        ).also {
            binding = it
        }.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) =
        binding?.run {
            topAppBar.setNavigationOnClickListener {
                findNavController().navigateUp()
            }
            topAppBar.title = "Movies of ${args.characterName}"
            setUpAdapter()
            setUpObserver()

        }?: Unit

    private fun setUpObserver(){
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.movies.
                    flowWithLifecycle(viewLifecycleOwner.lifecycle)
                .collectLatest {
                    movieAdapter.submitData(lifecycle, it)
                }
        }
    }

    private fun setUpAdapter() = binding?.run {
        moviesRecyclerView.apply {
            adapter = movieAdapter
            layoutManager = GridLayoutManager(context,2)
        }

        movieAdapter.addLoadStateListener { loadStates ->
            when(loadStates.refresh){
                is LoadState.Loading -> showProgressbar()
                is LoadState.NotLoading -> showList()
                is LoadState.Error -> {
                    if(movieAdapter.snapshot().isEmpty()){
                        showErrorMsg(loadStates.refresh as LoadState.Error)
                    } else {
                        showList()
                    }
                }
            }

        }

    }

    private fun showList() = binding?.run {
        moviesRecyclerView.isVisible = true
        textViewError.isVisible = false
        moviesProgressBar.isVisible = false
    }

    private fun showProgressbar() = binding?.run {
        moviesProgressBar.isVisible = true
        textViewError.isVisible = false
        moviesRecyclerView.isVisible = false
    }

    private fun showErrorMsg(errorLoadState: LoadState.Error) = binding?.run {
        moviesProgressBar.isVisible = false
        textViewError.isVisible = false
        textViewError.setText(R.string.network_error_msg)
    }


    override fun onDestroyView() {
        super.onDestroyView()
        binding = null
    }

}