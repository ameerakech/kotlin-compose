package imperial.mobile.postscompose.repository

import imperial.mobile.postscompose.api.ApiClient
import imperial.mobile.postscompose.api.ApiInterface
import imperial.mobile.postscompose.model.Post
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Response

class PostsRepository {

    val retrofit = ApiClient.buildApiClient(ApiInterface::class.java)

    suspend fun fetchPosts(): Response<List<Post>>{
        return withContext(Dispatchers.IO){
            retrofit.fetchPosts()
        }
    }
}