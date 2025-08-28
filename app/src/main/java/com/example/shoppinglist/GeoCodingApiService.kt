import com.example.shoppinglist.GeoCodingResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface GeoCodingApiService {

    @GET("geocoding/v5/mapbox.places/{coordinates}.json")
    suspend fun getAddressFromCoordinates(
        @Path("coordinates") coordinates: String, // Format: "longitude,latitude"
        @Query("access_token") accessToken: String
    ): GeoCodingResponse
}
