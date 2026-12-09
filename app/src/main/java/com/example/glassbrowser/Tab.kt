package com.example.glassbrowser

import android.graphics.Bitmap
import android.net.Uri

/** Egy böngészőlap: saját WebView, cím, bélyegkép és betöltési állapot. */
class Tab(val webView: GlassWebView) {
    /** Állandó azonosító: ezen a néven mentjük a lap bélyegképét. */
    var id: Long = System.nanoTime()

    var title: String = ""
    var url: String = MainActivity.START_URL

    /** Újraindításkor visszaállított lap: csak akkor töltjük be, ha kiválasztják. */
    var pendingUrl: String? = null
    var thumbnail: Bitmap? = null
    /** Az állapotsor mögötti rész átlagszíne, legutóbb mérve (lapváltó átmenethez). */
    var statusAvg: Int = 0
    /** Az állapotsor mögötti sáv legutóbbi képe (kicsinyítve), lapozás közbeni áttűnéshez. */
    var statusShot: Bitmap? = null
    var favicon: Bitmap? = null
    /** Igaz, amíg egy címsorból indított betöltés tart: ilyenkor nem dobjuk át más alkalmazásba. */
    var stayInBrowser: Boolean = false
    var loading: Boolean = false
    var progress: Int = 0
    /** Az oldal a helyén le van fordítva (Google Fordító). */
    var translated: Boolean = false
    /** Fut a fordítás, várjuk a visszajelzést. */
    var trPending: Boolean = false
    /** Privát lap: külön sütik / tárhely, nem kerül az előzmények közé, nem mentjük. */
    var isPrivate: Boolean = false
    /** Az oldal fejlécének színe (az állapotsor mögötti térköz kitöltéséhez); 0 = ismeretlen. */
    var padColor: Int = 0
    /** Az oldal tetején rögzített fejléc van (az állapotsor mögött a fejléc folytatódik). */
    var fixedHeader: Boolean = false
    /** A rögzített fejléc színe (amikor látszott), 0 = még nem ismert. */
    var headerColor: Int = 0
    /** Belső görgetés (képpont), ha az oldal nem a WebView-t görgeti, hanem egy belső elemet. */
    var innerScroll: Int = 0
    /** Képi fejléc-felismerés állapota (lásd MainActivity.probeRow). */
    var noHeader: Boolean = false
    var hdrHits: Int = 0
    var maxScroll: Int = 0
    /** A lapcsoport neve ("" = nincs csoportban). Csak a normál lapoknál használjuk. */
    var group: String = ""
    /** Átmeneti hálózati hibánál egyszer csendben újrapróbáljuk: melyik címet és mikor. */
    var retryUrl: String = ""
    var retryAt: Long = 0L
}

object Urls {
    fun isStart(url: String) = url.startsWith(MainActivity.START_URL)

    fun host(url: String): String = Uri.parse(url).host?.removePrefix("www.") ?: url
}
