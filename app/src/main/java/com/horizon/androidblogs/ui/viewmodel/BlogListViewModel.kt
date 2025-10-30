package com.horizon.androidblogs.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.horizon.androidblogs.domain.repository.BlogRepository
import com.horizon.androidblogs.domain.util.Result
import com.horizon.androidblogs.ui.blog_list.BlogListEvent
import com.horizon.androidblogs.ui.blog_list.BlogListState
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/*
* Diferencias entre init {} y .onStar {}:
* init:
* Se ejecuta una sola vez al crear la instancia del ViewModel.
* No depende de si alguien está observando el StateFlow.
* Garantiza que el código se corre apenas el ViewModel existe en memoria.
*
* onStar:
* onStart pertenece a Flow operators.
* Solo se ejecuta cuando alguien comienza a colectar el Flow (collect {} o collectAsState() en Compose).
* Si nunca hay un colector, ese código nunca se ejecuta.
* Si hay múltiples colecciones, se ejecutará cada vez que alguien comience a colectar.
*/

class BlogListViewModel(
    private val blogRepo: BlogRepository
) : ViewModel() {

    private val _state = MutableStateFlow(BlogListState())
    val state: StateFlow<BlogListState> = _state
        .onStart {
            getAllBlogs()
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000L),
            initialValue = _state.value
        )

    private val _events = Channel<BlogListEvent>()
    val events = _events.receiveAsFlow()

    private fun getAllBlogs() {
        viewModelScope.launch {
            val result = blogRepo.getAllBlogs()
            _state.update { it.copy(isLoading = true) }
            when (result) {
                is Result.Error<*> -> {
                    _state.update {
                        it.copy(
                            blogs = result.data.orEmpty(),
                            errorMessage = result.msg,
                            isLoading = false
                        )
                    }

                    result.msg?.let {
                        _events.send(BlogListEvent.Error(it))
                    }
                }

                is Result.Success<*> -> {
                    _state.update {
                        it.copy(
                            blogs = result.data.orEmpty().reversed(),
                            errorMessage = result.msg,
                            isLoading = false
                        )
                    }
                }
            }
        }
    }

}