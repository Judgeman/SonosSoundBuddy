package de.paul.sonoscontrol

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

/** Eine Version der App mit ihren Neuerungen, nach Bereichen gruppiert. */
data class Release(
    val version: String,
    /** Erscheinungsdatum, so wie es angezeigt wird. */
    val date: String,
    val sections: List<ReleaseSection>
)

data class ReleaseSection(val title: String, val items: List<String>)

/**
 * Alle Versionen, die neueste zuerst. Für eine neue Version oben einen Eintrag
 * ergänzen und `versionName`/`versionCode` in `app/build.gradle.kts` hochzählen.
 */
val ReleaseHistory = listOf(
    Release(
        version = "1.6.1",
        date = "14. Dezember 2026",
        sections = listOf(
            ReleaseSection(
                "Abspielen",
                listOf(
                    "Ab und zu lehnt ein Speaker „Play“ ab, obwohl alles in Ordnung ist – etwa morgens nach " +
                        "einer langen Pause (Fehler 501). Bisher blitzte dann kurz der SoundBuddy mit „Der Speaker " +
                        "hat „Play“ abgelehnt“ auf. Jetzt schaut die App eine Sekunde später nach: Spielt der " +
                        "Speaker doch, ist alles gut, sonst versucht sie es noch einmal. Die Meldung kommt erst, " +
                        "wenn auch das nicht klappt. Das gilt für den Play-Knopf, beim Starten von Musik und " +
                        "nach dem Mitnehmen.",
                    "Verschwindet eine Fehlermeldung, weil die nächste Abfrage geklappt hat, steht im Protokoll " +
                        "jetzt auch, ob der Speaker danach spielt."
                )
            )
        )
    ),
    Release(
        version = "1.6.0",
        date = "13. Dezember 2026",
        sections = listOf(
            ReleaseSection(
                "Musik aussuchen",
                listOf(
                    "Neu oben in der Musikauswahl: „Alle“ oder „Neu“. Bei „Neu“ stehen nur noch die Musik, " +
                        "die das Kind noch nie gespielt hat, und die Kategorien, in denen so etwas steckt – in " +
                        "großen Kategorien muss niemand mehr lange scrollen und suchen. „Neu“ trägt dasselbe " +
                        "bunte Funkeln wie die Cover, damit auch Kinder ohne Lesen es finden.",
                    "Die Wahl merkt sich das Tablet je Kind, auch nach einem Neustart der App.",
                    "Ist bei „Neu“ nichts mehr übrig, sagt die Auswahl „Du hast schon alles gehört!“, und ein " +
                        "großer Knopf „Alles zeigen“ schaltet zurück auf „Alle“."
                )
            )
        )
    ),
    Release(
        version = "1.5.1",
        date = "13. Dezember 2026",
        sections = listOf(
            ReleaseSection(
                "Musik starten",
                listOf(
                    "Werden zwei Kacheln fast gleichzeitig angetippt (zwei Finger oder ein schneller " +
                        "Doppeltipp), startet nur die erste. Bisher starteten beide auf einmal und räumten sich " +
                        "gegenseitig die Warteschlange aus: Dann kam etwa „Folge 1 steckt nicht mehr in der " +
                        "Playlist“, obwohl sie noch darin war, und am Ende lief womöglich gar nichts."
                )
            ),
            ReleaseSection(
                "WLAN",
                listOf(
                    "Kommt zu einem Speaker kurz gar keine Verbindung zustande – meist ein paar Sekunden " +
                        "Funkloch am Tablet –, versucht es die App nach einer halben Sekunde noch einmal, statt " +
                        "gleich „Der Speaker ist im WLAN gerade nicht erreichbar“ zu zeigen. Ein Tipp der Kinder " +
                        "klappt dann einfach etwas später. Im Protokoll steht das einmal als Problem und als Erledigt."
                )
            ),
            ReleaseSection(
                "Vor und Zurück",
                listOf(
                    "Dauert ein Sprung zum nächsten oder vorherigen Titel länger als eine halbe Sekunde, zeigt " +
                        "der Knopf einen Ladekreis. Bis Sonos den Sprung angenommen hat, zählen weitere Tipps " +
                        "nicht – sonst spränge die Musik nach einem Funkloch gleich mehrere Titel weiter.",
                    "Hängt ein Befehl, springt der Play/Pause-Knopf nicht mehr kurz auf den alten Stand zurück."
                )
            ),
            ReleaseSection(
                "Protokoll",
                listOf(
                    "Antwortet im WLAN unter einer Adresse kein Speaker, steht jetzt auch sein Name dabei – " +
                        "etwa „Küche“ unter http://192.168.178.147:1400 statt nur der Adresse."
                )
            )
        )
    ),
    Release(
        version = "1.5.0",
        date = "6. Dezember 2026",
        sections = listOf(
            ReleaseSection(
                "Protokoll",
                listOf(
                    "Neu in den Einstellungen: „Protokoll“. Dort steht, welche Fehlermeldungen auf dem " +
                        "Startbildschirm standen – auch wenn sie längst wieder verschwunden sind und die Kinder " +
                        "nicht sagen können, was da stand.",
                    "Zu jeder Fehlermeldung steht, wobei sie kam, wie lange sie zu sehen war und wodurch sie " +
                        "wieder wegging: die nächste Abfrage hat geklappt, ein Knopfdruck, „Okay“ oder ein anderer Speaker.",
                    "Auch Probleme ohne Meldung stehen dort, und ob ein neuer Versuch oder ein Ersatzweg geholfen " +
                        "hat – etwa die Sonos-Cloud statt des WLANs oder eine neu geholte Gruppe.",
                    "Stürzt die App ab, steht auch das im Protokoll.",
                    "Der Filter zeigt nur Fehler, auch Probleme im Hintergrund oder alles. Das Protokoll lässt " +
                        "sich teilen (etwa per E-Mail) und leeren; es bleibt über einen Neustart der App erhalten."
                )
            ),
            ReleaseSection(
                "Speaker-Auswahl",
                listOf(
                    "War ein Speaker kurz weg (Strom aus, Neustart) und ist wieder da, steht er von selbst " +
                        "wieder in der Auswahl auf dem Homescreen. Bisher tauchte er erst nach „Speaker-Liste " +
                        "aktualisieren“ in den Einstellungen wieder auf.",
                    "Ist gerade kein freigegebener Speaker erreichbar, steht auf dem Homescreen „Gerade ist kein " +
                        "Speaker erreichbar“ statt „Es sind noch keine Speaker freigegeben“.",
                    "Im Protokoll steht, wann ein Speaker verschwunden und wann er wieder aufgetaucht ist."
                )
            )
        )
    ),
    Release(
        version = "1.4.0",
        date = "15. November 2026",
        sections = listOf(
            ReleaseSection(
                "Steuerung direkt im WLAN",
                listOf(
                    "Die App steuert die Speaker jetzt direkt im WLAN, so wie die Sonos-App – ohne Umweg über " +
                        "die Sonos-Cloud. Knöpfe, Lautstärke und das Starten von Musik reagieren dadurch deutlich schneller.",
                    "Hakt die Verbindung der Speaker zur Sonos-Cloud (etwa „Kein Household im Sonos-Account " +
                        "gefunden“ oder Timeouts), funktioniert die App trotzdem.",
                    "Was gerade läuft, fragt die App alle 2 statt alle 5 Sekunden ab.",
                    "Findet das Tablet im WLAN keinen Speaker, steuert die App wie bisher über die Sonos-Cloud " +
                        "und versucht es jede Minute erneut im WLAN. Fehlermeldungen nennen dann auch den Grund.",
                    "Findet die Suche im WLAN keinen Speaker, nutzt die App die Adressen, die die Sonos-Cloud zu " +
                        "den Speakern nennt, und merkt sie sich.",
                    "Ein einzelner Aussetzer bei wackligem Netz lässt nicht mehr gleich eine Meldung aufpoppen.",
                    "Über die Sonos-Cloud: Ändert sich die Gruppe der Speaker, etwa beim „Musik mitnehmen“, " +
                        "wiederholt die App den Schritt, statt „ERROR_RESOURCE_GONE“ zu melden."
                )
            ),
            ReleaseSection(
                "Einstellungen",
                listOf(
                    "Unter Speaker steht, wie die App gerade steuert. Mit „Über die Sonos-Cloud steuern“ lässt " +
                        "sich auf diesem Tablet auf den bisherigen Weg zurückschalten, falls im WLAN etwas nicht klappt.",
                    "Antwortet die Sonos-Cloud nicht, lädt der Musik-Katalog seine Einträge direkt von den Speakern im WLAN."
                )
            )
        )
    ),
    Release(
        version = "1.3.0",
        date = "13. November 2026",
        sections = listOf(
            ReleaseSection(
                "Musik mitnehmen",
                listOf(
                    "Neuer Knopf neben dem Speaker (Note mit Pfeil): Die Kinder nehmen die Musik selbst in " +
                        "einen anderen Raum mit – etwa vom Kinderzimmer ins Bad zum Zähneputzen.",
                    "Ein Tipp öffnet „Wo möchtest du weiterhören?“ mit allen anderen Speakern, die auf dem " +
                        "Tablet auswählbar sind, als große Kacheln mit ihrem Icon.",
                    "Die Musik läuft im neuen Raum an derselben Stelle weiter. Der alte Raum spielt noch " +
                        "15 Sekunden mit, damit die Kinder Zeit haben, hinüberzugehen, dann hört er auf.",
                    "Holen die Kinder die Musik in diesen 15 Sekunden zurück, spielt der alte Raum einfach " +
                        "weiter. Startet im alten Raum neue Musik, läuft sie nur dort – die mitgenommene spielt im " +
                        "neuen Raum weiter.",
                    "Danach ist der neue Raum auf dem Tablet gewählt, und das Tier am Cover liest oder tanzt " +
                        "dort weiter.",
                    "Steht der neue Speaker lauter als seine maximale Lautstärke, wird er vorher " +
                        "heruntergeregelt.",
                    "Welche Räume zur Wahl stehen, bestimmt weiter „auf dem Homescreen auswählbar“ in den " +
                        "Speaker-Einstellungen. Ist nur ein Speaker auswählbar, gibt es den Knopf nicht."
                )
            )
        )
    ),
    Release(
        version = "1.2.1",
        date = "6. November 2026",
        sections = listOf(
            ReleaseSection(
                "Musik abspielen",
                listOf(
                    "Wiederholen ist beim Start immer aus: Alben, Playlisten und Hörbücher laufen einmal " +
                        "durch und hören dann auf.",
                    "Bisher blieb Wiederholen an, wenn es in der Sonos-App eingeschaltet war – die Musik " +
                        "lief dann in Dauerschleife, bei „Einen wiederholen“ sogar immer derselbe Titel."
                )
            )
        )
    ),
    Release(
        version = "1.2.0",
        date = "3. November 2026",
        sections = listOf(
            ReleaseSection(
                "Kategorie aus einer Sonos-Playlist",
                listOf(
                    "Neue Art von Kategorie, z. B. für Hörbücher: Sie hängt an genau einer Sonos-Playlist, " +
                        "und jedes Album darin ist ein eigener Eintrag – mit eigenem Cover.",
                    "Ein Tipp spielt nur dieses eine Album, nicht die ganze Playlist.",
                    "Neue Alben legst du nur noch in der Sonos-App in die Playlist: Die App übernimmt sie " +
                        "beim Öffnen der Musikauswahl von selbst und lässt sie für die Kinder funkeln. Was du " +
                        "aus der Playlist nimmst, verschwindet auch in der App.",
                    "Anlegen in der Musikauswahl über „Kategorie aus Sonos-Playlist“. „Neu laden“ in der " +
                        "Auswahl holt die Playlisten frisch von Sonos – etwa nach dem Anlegen einer neuen " +
                        "Playlist in der Sonos-App.",
                    "Abspielen klappt nur, wenn das Tablet im selben WLAN ist wie die Speaker. Alle Tablets " +
                        "brauchen diese Version, sonst lassen sich die Alben dort nicht abspielen.",
                    "Hat ein Tablet die Kategorie noch mit einer älteren Version übernommen, verbindet die " +
                        "neue Version sie nach dem Update von selbst wieder mit ihrer Playlist."
                )
            )
        )
    ),
    Release(
        version = "1.1.1",
        date = "25. Oktober 2026",
        sections = listOf(
            ReleaseSection(
                "Musik aussuchen",
                listOf(
                    "„Zurück“ aus einer Kategorie landet wieder an derselben Stelle der Kategorien statt " +
                        "ganz oben.",
                    "Die Musikauswahl merkt sich je Profil die zuletzt offene Kategorie und wie weit " +
                        "gescrollt war – nach dem Abspielen geht sie wieder genau dort auf.",
                    "Eine neu geöffnete Kategorie beginnt immer oben."
                )
            ),
            ReleaseSection(
                "Einstellungen",
                listOf(
                    "„Zurück“ landet wieder an derselben Stelle der vorherigen Seite statt ganz oben – etwa " +
                        "aus einer Kategorie zurück in der Musikauswahl oder aus dem Sonos-Katalog zurück in " +
                        "der Kategorie.",
                    "Eine neu geöffnete Seite beginnt oben."
                )
            )
        )
    ),
    Release(
        version = "1.1.0",
        date = "12. Oktober 2026",
        sections = listOf(
            ReleaseSection(
                "Neue Musik funkelt",
                listOf(
                    "Was ein Kind noch nie gespielt hat, trägt in seiner Musikauswahl ein buntes Funkeln – " +
                        "ebenso die Kategorie, in der so etwas steckt.",
                    "Das gilt je Kinder-Profil: Hört Mia etwas, bleibt es für Paul neu.",
                    "Sobald die Musik startet, ist sie für das Kind nicht mehr neu. Was beim Update schon " +
                        "in der Auswahl war, gilt als gespielt."
                )
            ),
            ReleaseSection(
                "Einstellungen",
                listOf(
                    "Auf der Seite einer Kategorie zeigt der Funkel-Knopf an jedem Eintrag, für welche " +
                        "Kinder er neu ist, und stellt das je Kind um.",
                    "Im Menü der Kategorie: „Alle als neu markieren“ und „Alle als gespielt markieren“.",
                    "Neuer Bereich „Zuletzt gespielt“ mit den letzten Abspielvorgängen auf diesem Tablet – " +
                        "„Wieder neu“ lässt etwas, das man selbst zum Ausprobieren gespielt hat, für das Kind " +
                        "wieder funkeln."
                )
            ),
            ReleaseSection(
                "Mehrere Tablets",
                listOf(
                    "Was die Kinder gespielt und die Eltern als neu markiert haben, gleichen alle Tablets " +
                        "mit Cloud-Abgleich untereinander ab – die neueste Änderung gewinnt.",
                    "Beim Übertragen als Datei oder im WLAN reist es ebenfalls mit.",
                    "Braucht die neue Version des Relay-Workers; ohne sie steht unter „Tablets abgleichen“ " +
                        "ein Hinweis."
                )
            )
        )
    ),
    Release(
        version = "1.0.0",
        date = "7. Oktober 2026",
        sections = listOf(
            ReleaseSection(
                "Homescreen",
                listOf(
                    "Speaker-Auswahl oben mit Icon und Namen. Ist nur ein Speaker freigegeben, ist er " +
                        "automatisch gewählt, sonst kommt beim Start der zuletzt gewählte zurück.",
                    "Profil-Auswahl daneben mit dem Tier des Kindes, nach derselben Logik.",
                    "Aktuelle Wiedergabe über den ganzen Bildschirm: großes Cover, Titel und Interpret, " +
                        "Fortschrittsbalken („Live“ bei Radio) und die Lautstärke in Prozent.",
                    "Große Knöpfe für zurück, Play/Pause und weiter – ausgegraut, wenn die Quelle kein " +
                        "Springen erlaubt.",
                    "Senkrechte Lautstärke-Leiste mit 10 großen Stufen bis zur Maximal-Lautstärke des " +
                        "Speakers: tippen, ziehen oder + / −.",
                    "Der Hintergrund nimmt die Farben des Covers an und blendet beim Titelwechsel sanft über.",
                    "Kleine Akku-Anzeige und App-Version oben rechts in der Kopfzeile. Am Strom grün mit " +
                        "Blitz, ab 20 % rot."
                )
            ),
            ReleaseSection(
                "Musik aussuchen",
                listOf(
                    "Der Knopf „Musik aussuchen“ zeigt die Musik des Profils: erst die Kategorien als " +
                        "große Bild-Kacheln, dann die Cover.",
                    "Ein Tipp spielt die Musik sofort auf dem gewählten Speaker. Solange sie startet, " +
                        "zeigt ein Popup Cover, Namen und Ladekreis.",
                    "Bei „Kinder entscheiden“ wählen die Kinder per Bild: „Der Reihe nach“ (Entenfamilie) " +
                        "oder „Durcheinander“ (Würfel)."
                )
            ),
            ReleaseSection(
                "Tiere und Figuren",
                listOf(
                    "Das Tier des Profils sitzt am Cover: Es tanzt mit bunten Noten zur Musik oder liest " +
                        "aus einem Bilderbuch vor, schläft bei Pause und hüpft beim Antippen.",
                    "Ein kleineres Tier läuft auf dem Fortschrittsbalken mit.",
                    "Tierbesuch: Alle 10–20 Minuten schaut ein Profil-Tier vorbei und winkt. Lange auf " +
                        "„SoundBuddy“ drücken holt sofort eins.",
                    "Geht etwas schief, erscheint der SoundBuddy – ein kleiner lila Lautsprecher mit " +
                        "ausgestecktem Stecker – statt einer nüchternen Fehlermeldung."
                )
            ),
            ReleaseSection(
                "Musikauswahl",
                listOf(
                    "Kategorien und Musik werden einmal zentral angelegt und den Profilen zugewiesen.",
                    "Reihenfolge von Kategorien und Musik per Drag & Drop oder mit Pfeilen ändern; langes " +
                        "Drücken auf einen Pfeil setzt ganz nach oben bzw. unten.",
                    "Pro Kategorie: Bild (gezeichnete Szene, Icon, Tier oder eigenes Foto), welche Profile " +
                        "sie sehen, Sortierung (manuell, alphabetisch oder nach Hinzufügen), " +
                        "Abspielreihenfolge, Tier am Cover (Tanzen oder Vorlesen) und wo neue Musik landet.",
                    "Eigene Bilder auch für einzelne Musik-Einträge, z. B. für Sonos-Playlisten ohne Cover.",
                    "Sonos-Katalog mit allen Favoriten und Playlisten: Suche (auch nach Künstler), Filter " +
                        "nach Art, Hinweis „Noch in keiner Kategorie“ samt Filter „Ohne Kategorie“ und " +
                        "Titelliste von Sonos-Playlisten."
                )
            ),
            ReleaseSection(
                "Speaker und Profile",
                listOf(
                    "Pro Speaker: auf dem Homescreen freigeben, Icon wählen und maximale Lautstärke " +
                        "(5–100 %) festlegen. Neu gefundene Speaker sind als „Neu“ markiert.",
                    "Wird ein Speaker woanders über sein Maximum gestellt, regelt die App ihn wieder herunter.",
                    "Kinder-Profile mit Namen und Tier-Icon (18 gezeichnete Tiere, Einhorn, Pikachu), " +
                        "pro Tablet aktivierbar."
                )
            ),
            ReleaseSection(
                "Mehrere Tablets",
                listOf(
                    "Den Stand eines Tablets auf andere übertragen: automatisch über die Cloud, im WLAN " +
                        "mit vierstelligem Code oder als ZIP-Datei.",
                    "Das empfangende Tablet wählt, was es übernimmt: Profile und Musik, " +
                        "Speaker-Einstellungen, Speaker-Freigabe und Passwort.",
                    "Die Daten bleiben je Sonos-Haushalt getrennt."
                )
            ),
            ReleaseSection(
                "Einstellungen und Sicherheit",
                listOf(
                    "Einstellungen mit Passwort schützen; gespeichert wird nur ein Hash.",
                    "Anmeldung über das Sonos-Konto; abgelaufene Zugänge werden automatisch erneuert.",
                    "Bei ausgeschaltetem Display läuft nichts im Hintergrund.",
                    "Versionsanzeige und diese Release Notes in den Einstellungen."
                )
            )
        )
    )
)

/** Unterseite der Settings: alle Versionen mit ihren Neuerungen, die neueste oben. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReleaseNotesScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Release Notes") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Zurück")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(bottom = 32.dp)
        ) {
            ReleaseHistory.forEachIndexed { index, release ->
                item {
                    if (index > 0) HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                    ReleaseHeader(release)
                }
                release.sections.forEach { section ->
                    item { ReleaseSectionBlock(section) }
                }
            }
        }
    }
}

@Composable
private fun ReleaseHeader(release: Release) {
    Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                "Version ${release.version}",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            // Laufen auf den Tablets verschiedene Versionen, sieht man so, welche diese ist
            if (release.version == BuildConfig.VERSION_NAME) {
                Spacer(modifier = Modifier.width(8.dp))
                InstalledBadge()
            }
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            release.date,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun InstalledBadge() {
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.secondaryContainer,
        contentColor = MaterialTheme.colorScheme.onSecondaryContainer
    ) {
        Text(
            "Installiert",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
        )
    }
}

@Composable
private fun ReleaseSectionBlock(section: ReleaseSection) {
    Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)) {
        Text(section.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        section.items.forEach { item ->
            Row(modifier = Modifier.padding(top = 4.dp)) {
                Text("•", style = MaterialTheme.typography.bodyMedium, modifier = Modifier.width(16.dp))
                Text(item, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
            }
        }
    }
}
