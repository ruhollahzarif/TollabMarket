package ir.ruhollahzarif.tollabmarket.data.repository

import ir.ruhollahzarif.tollabmarket.data.remote.api.SliderApi
import ir.ruhollahzarif.tollabmarket.domain.model.Slider
import ir.ruhollahzarif.tollabmarket.domain.repository.SliderRepository
import ir.ruhollahzarif.tollabmarket.domain.result.RepositoryResult
import javax.inject.Inject

class SliderRepositoryImpl @Inject constructor(
    private val api: SliderApi
) : BaseRepository(), SliderRepository {

    override suspend fun getAllSliders(): RepositoryResult<List<Slider>> =
        safeApiCall { api.getAllSliders() }

    override suspend fun getSliderById(id: Long): RepositoryResult<Slider> =
        safeApiCall { api.getSliderById(id) }
}

