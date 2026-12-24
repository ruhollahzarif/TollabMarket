package ir.ruhollahzarif.tollabmarket.domain.repository

import ir.ruhollahzarif.tollabmarket.domain.model.Slider
import ir.ruhollahzarif.tollabmarket.domain.result.RepositoryResult

interface SliderRepository {
    suspend fun getAllSliders(): RepositoryResult<List<Slider>>
    suspend fun getSliderById(id: Long): RepositoryResult<Slider>
}
