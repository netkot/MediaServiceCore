package com.liskovsoft.youtubeapi.service

import com.liskovsoft.youtubeapi.service.internal.FormatInfoWrapper

/**
 * Quest VR support: YouTube sends the real spherical formats (VR180 / 360 meshes) only to the VR client,
 * TV clients get them flattened. When enabled, the VR client is tried first, the usual clients remain as fallbacks.
 */
object YouTubeVrClient {
    @JvmStatic
    fun setPreferVrClient(prefer: Boolean) {
        FormatInfoWrapper.setPreferVrClient(prefer)
    }
}
