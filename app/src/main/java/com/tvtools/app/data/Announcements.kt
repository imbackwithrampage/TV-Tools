package com.tvtools.app.data

import android.content.res.Resources
import com.tvtools.app.BuildConfig
import com.tvtools.app.R

/**
 * A local beta test announcement. The remote [AnnouncementFeed] stays the long-term
 * source; this is the immediate notice shown in beta builds.
 * Named LocalAnnouncement so it does not clash with the remote-feed model.
 */
data class LocalAnnouncement(
    val id: String,
    val title: String,
    val body: String,
    val url: String,
    val urlLabel: String,
)

/** Local beta test announcement. A future remote feed can replace it. */
val BETA_TEST_ANNOUNCEMENT = LocalAnnouncement(
    id = "beta-telegram-test-1",
    title = "Join TV Tools Discussions",
    body = "Follow beta builds, report issues, and send feedback on GitHub Discussions.",
    url = "https://github.com/imbackwithrampage/TV-Tools/discussions",
    urlLabel = "Open GitHub Discussions",
)

/** Beta builds only: the announcement is absent from stable builds. */
fun currentAnnouncement(): LocalAnnouncement? = if (BuildConfig.IS_BETA) BETA_TEST_ANNOUNCEMENT else null

/** Same gate as [currentAnnouncement], with the visible text translated for the current locale. */
fun currentAnnouncement(res: Resources): LocalAnnouncement? = if (BuildConfig.IS_BETA) {
    BETA_TEST_ANNOUNCEMENT.copy(
        title = res.getString(R.string.announcement_beta_title),
        body = res.getString(R.string.announcement_beta_body),
        urlLabel = res.getString(R.string.announcement_beta_join),
    )
} else {
    null
}
