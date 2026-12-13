package de.paul.sonoscontrol

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyGridState
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.ArrowDropDown
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.LibraryMusic
import androidx.compose.material.icons.rounded.QuestionMark
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties

/**
 * Profil-Auswahl neben dem Speaker-Dropdown: zeigt nur das Icon des gewählten
 * Profils. Gibt es nur ein aktives Profil, ist es fest gewählt (ohne Pfeil).
 */
@Composable
fun ProfileDropdown(
    profiles: List<ProfileWithMusic>,
    selectedProfile: ProfileWithMusic?,
    expanded: Boolean,
    onExpandedChange: (Boolean) -> Unit,
    onSelectProfile: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    val canChoose = profiles.size > 1

    Box(modifier = modifier) {
        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
            modifier = Modifier
                .clip(RoundedCornerShape(24.dp))
                .clickable(enabled = canChoose) { onExpandedChange(true) }
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(
                    start = 14.dp,
                    end = if (canChoose) 4.dp else 14.dp,
                    top = 14.dp,
                    bottom = 14.dp
                )
            ) {
                if (selectedProfile != null) {
                    ProfileIconBadge(selectedProfile.profile.icon, size = 56.dp)
                } else {
                    NoProfileBadge(size = 56.dp)
                }
                if (canChoose) {
                    Icon(
                        Icons.Rounded.ArrowDropDown,
                        contentDescription = "Profil auswählen",
                        tint = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.size(40.dp)
                    )
                }
            }
        }

        DropdownMenu(expanded = expanded, onDismissRequest = { onExpandedChange(false) }) {
            profiles.forEach { entry ->
                DropdownMenuItem(
                    text = { Text(entry.profile.name, style = MaterialTheme.typography.titleLarge) },
                    leadingIcon = { ProfileIconBadge(entry.profile.icon, size = 56.dp) },
                    trailingIcon = {
                        if (entry.profile.id == selectedProfile?.profile?.id) {
                            Icon(Icons.Rounded.Check, contentDescription = "Ausgewählt")
                        }
                    },
                    onClick = {
                        onExpandedChange(false)
                        onSelectProfile(entry.profile.id)
                    },
                    modifier = Modifier.padding(vertical = 4.dp)
                )
            }
        }
    }
}

/** Platzhalter, solange bei mehreren Profilen noch keins gewählt ist. */
@Composable
private fun NoProfileBadge(size: Dp) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .size(size)
            .background(MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.2f), CircleShape)
    ) {
        Icon(
            Icons.Rounded.QuestionMark,
            contentDescription = "Kein Profil gewählt",
            tint = MaterialTheme.colorScheme.onPrimaryContainer,
            modifier = Modifier.size(size * 0.55f)
        )
    }
}

/**
 * Großer Knopf ganz unten auf dem Homescreen, der die Musikauswahl des
 * gewählten Profils öffnet. Ohne gewähltes Profil öffnet er die Profil-Auswahl.
 */
@Composable
fun MusicChooserButton(
    selectedProfile: ProfileWithMusic?,
    isStartingMusic: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val hasMusic = selectedProfile?.playableCategories?.isNotEmpty() == true
    Button(
        onClick = onClick,
        enabled = selectedProfile == null || hasMusic,
        shape = RoundedCornerShape(28.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
        ),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        modifier = modifier
            .fillMaxWidth()
            .height(76.dp)
    ) {
        if (selectedProfile != null) {
            ProfileIconBadge(selectedProfile.profile.icon, size = 52.dp)
        } else {
            Icon(Icons.Rounded.LibraryMusic, contentDescription = null, modifier = Modifier.size(44.dp))
        }
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = when {
                selectedProfile == null -> "Wer hört Musik? Tippe hier!"
                !hasMusic -> "Noch keine Musik ausgesucht"
                else -> "Musik aussuchen"
            },
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f, fill = false)
        )
        if (isStartingMusic) {
            Spacer(modifier = Modifier.width(16.dp))
            CircularProgressIndicator(
                strokeWidth = 3.dp,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier.size(28.dp)
            )
        }
    }
}

/**
 * Wo die Musikauswahl eines Profils zuletzt stand: welche Kategorie offen war und wie weit
 * gescrollt. Lebt außerhalb des Popups, damit es nach dem Abspielen wieder genau dort aufgeht.
 */
@Stable
class MusicPickerPosition {
    /** Zuletzt geöffnete Kategorie, null = Übersicht der Kategorien. */
    var openCategoryId: Long? by mutableStateOf(null)
        private set
    // „Alle“ und „Neu“ scrollen je für sich — wer zurück auf „Alle“ schaltet, steht wieder, wo er war
    private val overviewGrids = mapOf(false to LazyGridState(), true to LazyGridState())
    private val categoryGrids = mutableMapOf<Pair<Long, Boolean>, LazyGridState>()

    fun overviewGrid(onlyNew: Boolean): LazyGridState = overviewGrids.getValue(onlyNew)

    fun categoryGrid(categoryId: Long, onlyNew: Boolean): LazyGridState =
        categoryGrids.getOrPut(categoryId to onlyNew) { LazyGridState() }

    /** Eine frisch geöffnete Kategorie beginnt oben. */
    fun open(categoryId: Long) {
        categoryGrids.clear()
        openCategoryId = categoryId
    }

    fun backToOverview() {
        openCategoryId = null
    }
}

/**
 * Großes Popup mit der Musikauswahl des Profils. Bei mehreren Kategorien
 * kommen zuerst die Kategorien als große Bild-Kacheln, ein Tipp öffnet deren
 * Musik. Ein Tipp auf die Musik spielt sie auf dem gewählten Speaker —
 * bei „Kinder entscheiden" wird vorher gefragt: der Reihe nach oder durcheinander.
 * [onPlay] bekommt die Wahl der Kinder (oder null = Einstellung der Kategorie).
 * Musik, die das Profil laut [playedMusic] noch nie gespielt hat, funkelt bunt — und ebenso ihre Kategorie.
 * Mit [onlyNew] („Neu“ statt „Alle“) stehen nur noch diese da: neue Musik und Kategorien, in denen welche steckt.
 * Geöffnet wird dort, wo [position] zuletzt stand.
 */
@Composable
fun MusicPickerDialog(
    profile: ProfileWithMusic,
    position: MusicPickerPosition,
    playedMusic: Set<String>?,
    onlyNew: Boolean,
    onOnlyNewChange: (Boolean) -> Unit,
    onPlay: (MusicItem, Boolean?) -> Unit,
    onDismiss: () -> Unit
) {
    // Solange nicht geladen ist, was schon gespielt wurde, ist nichts neu — sonst blinkt alles kurz auf
    val isNew: (MusicItem) -> Boolean = { item -> playedMusic != null && item.playedKey !in playedMusic }
    // Ebenso wird erst gefiltert, wenn das bekannt ist — sonst wäre kurz alles weg
    val filtering = onlyNew && playedMusic != null
    val categories = profile.playableCategories
    var askOrderFor by remember { mutableStateOf<MusicItem?>(null) }
    // Bei nur einer Kategorie gleich deren Musik
    val openCategory = categories.singleOrNull()
        ?: categories.firstOrNull { it.category.id == position.openCategoryId }
    val canGoBack = openCategory != null && categories.size > 1
    val shownCategories = if (filtering) categories.filter { it.items.any(isNew) } else categories
    val shownItems = openCategory?.items?.let { items -> if (filtering) items.filter(isNew) else items }.orEmpty()
    // „Neu“ ist an, aber in dieser Ansicht ist nichts mehr neu
    val allHeard = filtering && (if (openCategory == null) shownCategories.isEmpty() else shownItems.isEmpty())

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        // Zurück-Taste: erst die Frage schließen, dann zurück zu den Kategorien, dann Popup zu
        BackHandler(enabled = askOrderFor != null || canGoBack) {
            if (askOrderFor != null) askOrderFor = null else position.backToOverview()
        }

        Surface(
            shape = RoundedCornerShape(32.dp),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 6.dp,
            modifier = Modifier
                .fillMaxWidth(0.94f)
                .fillMaxHeight(0.9f)
        ) {
            // Auf schmalen Tablets stehen bei „Alle“/„Neu“ nur die Bilder, damit der Titel noch Platz hat
            BoxWithConstraints(propagateMinConstraints = true) {
                val filterLabels = maxWidth >= 720.dp
                Column {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(start = 20.dp, end = 16.dp, top = 16.dp, bottom = 8.dp)
                    ) {
                        if (canGoBack) {
                            FilledTonalIconButton(onClick = position::backToOverview, modifier = Modifier.size(64.dp)) {
                                Icon(
                                    Icons.AutoMirrored.Rounded.ArrowBack,
                                    contentDescription = "Zurück",
                                    modifier = Modifier.size(40.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                        }
                        if (openCategory != null) {
                            CategoryImageView(openCategory, size = 64.dp)
                        } else {
                            ProfileIconBadge(profile.profile.icon, size = 64.dp)
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Text(
                            openCategory?.category?.name ?: "Musik für ${profile.profile.name}",
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f)
                        )
                        // Ohne zu wissen, was schon gespielt wurde, gibt es nichts zu filtern
                        if (playedMusic != null) {
                            Spacer(modifier = Modifier.width(12.dp))
                            MusicFilterSwitch(onlyNew = onlyNew, showLabels = filterLabels, onChange = onOnlyNewChange)
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        FilledTonalIconButton(onClick = onDismiss, modifier = Modifier.size(64.dp)) {
                            Icon(Icons.Rounded.Close, contentDescription = "Schließen", modifier = Modifier.size(40.dp))
                        }
                    }

                    if (allHeard) {
                        AllHeardHint(
                            profileIcon = profile.profile.icon,
                            text = if (openCategory == null) "Du hast schon alles gehört!" else "Hier hast du schon alles gehört!",
                            onShowAll = { onOnlyNewChange(false) }
                        )
                    } else {
                        // Je Ansicht (und je „Alle“/„Neu“) ein eigenes Raster mit eigener Scroll-Position aus [position]
                        key(openCategory?.category?.id, filtering) {
                            LazyVerticalGrid(
                                columns = GridCells.Adaptive(minSize = 150.dp),
                                state = openCategory?.let { position.categoryGrid(it.category.id, filtering) }
                                    ?: position.overviewGrid(filtering),
                                horizontalArrangement = Arrangement.spacedBy(16.dp),
                                verticalArrangement = Arrangement.spacedBy(16.dp),
                                contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 8.dp, bottom = 24.dp)
                            ) {
                                if (openCategory == null) {
                                    items(shownCategories, key = { "category-${it.category.id}" }) { category ->
                                        PickerTile(
                                            title = category.category.name,
                                            isNew = category.items.any(isNew),
                                            onClick = { position.open(category.category.id) }
                                        ) { CategoryImageView(category) }
                                    }
                                } else {
                                    items(shownItems, key = { "item-${it.id}" }) { item ->
                                        PickerTile(
                                            title = item.name,
                                            isNew = isNew(item),
                                            onClick = {
                                                val ask = openCategory.category.playOrderMode == PlayOrder.CHILD_CHOICE &&
                                                    item.hasMultipleTracks
                                                if (ask) askOrderFor = item else onPlay(item, null)
                                            }
                                        ) { MusicItemImage(item) }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        askOrderFor?.let { item ->
            PlayOrderQuestion(
                item = item,
                onChoose = { shuffle ->
                    askOrderFor = null
                    onPlay(item, shuffle)
                },
                onDismiss = { askOrderFor = null }
            )
        }
    }
}

@Composable
private fun PickerTile(title: String, isNew: Boolean, onClick: () -> Unit, image: @Composable () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
            .padding(4.dp)
    ) {
        Box {
            image()
            if (isNew) NewBadge(modifier = Modifier.align(Alignment.TopEnd).padding(6.dp))
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            title,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
    }
}

/**
 * Buntes Funkeln oben rechts am Bild: Das Kind hat diese Musik noch nie gespielt. Ein Bild statt
 * „Neu“, damit auch Kinder ohne Lesen es verstehen; der weiße Sticker mit Schatten hebt es von jedem Cover ab.
 */
@Composable
private fun NewBadge(modifier: Modifier = Modifier, contentDescription: String? = "Neu") {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .size(44.dp)
            .shadow(3.dp, CircleShape)
            .background(Color.White, CircleShape)
    ) {
        Icon(NewMusicIcon, contentDescription = contentDescription, tint = Color.Unspecified, modifier = Modifier.size(38.dp))
    }
}

/**
 * „Alle“ oder „Neu“ oben in der Musikauswahl. „Neu“ trägt dasselbe Funkeln wie die Cover, damit auch
 * Kinder ohne Lesen wissen, was dann noch zu sehen ist; die Wörter stehen nur dabei, wenn Platz ist.
 */
@Composable
private fun MusicFilterSwitch(onlyNew: Boolean, showLabels: Boolean, onChange: (onlyNew: Boolean) -> Unit) {
    Surface(
        shape = CircleShape,
        color = MaterialTheme.colorScheme.secondaryContainer,
        modifier = Modifier.height(64.dp)
    ) {
        Row(modifier = Modifier.padding(4.dp).selectableGroup()) {
            FilterChoice(selected = !onlyNew, label = "Alle", showLabel = showLabels, onClick = { onChange(false) }) {
                Icon(Icons.Rounded.LibraryMusic, contentDescription = null, modifier = Modifier.size(36.dp))
            }
            FilterChoice(selected = onlyNew, label = "Neu", showLabel = showLabels, onClick = { onChange(true) }) {
                NewBadge(contentDescription = null)
            }
        }
    }
}

@Composable
private fun FilterChoice(
    selected: Boolean,
    label: String,
    showLabel: Boolean,
    onClick: () -> Unit,
    icon: @Composable () -> Unit
) {
    val colors = MaterialTheme.colorScheme
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxHeight()
            .clip(CircleShape)
            .background(if (selected) colors.primary else Color.Transparent)
            .selectable(selected = selected, role = Role.RadioButton, onClick = onClick)
            .then(if (showLabel) Modifier else Modifier.semantics { contentDescription = label })
            .padding(horizontal = if (showLabel) 14.dp else 6.dp)
    ) {
        CompositionLocalProvider(LocalContentColor provides if (selected) colors.onPrimary else colors.onSecondaryContainer) {
            icon()
            if (showLabel) {
                Spacer(modifier = Modifier.width(8.dp))
                Text(label, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            }
        }
    }
}

/** „Neu“ ist an, aber hier ist nichts mehr neu: das Tier des Kindes und ein großer Knopf zurück zu „Alle“. */
@Composable
private fun AllHeardHint(profileIcon: ProfileIcon, text: String, onShowAll: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        ProfileIconBadge(profileIcon, size = 120.dp)
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = onShowAll,
            shape = RoundedCornerShape(28.dp),
            contentPadding = PaddingValues(horizontal = 28.dp, vertical = 8.dp),
            modifier = Modifier.height(76.dp)
        ) {
            Icon(Icons.Rounded.LibraryMusic, contentDescription = null, modifier = Modifier.size(40.dp))
            Spacer(modifier = Modifier.width(12.dp))
            Text("Alles zeigen", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        }
    }
}

/** „Wie soll es laufen?" — zwei große Knöpfe mit Bildern, damit auch Kinder ohne Lesen wählen können. */
@Composable
private fun PlayOrderQuestion(item: MusicItem, onChoose: (shuffle: Boolean) -> Unit, onDismiss: () -> Unit) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(shape = RoundedCornerShape(32.dp), tonalElevation = 6.dp) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(24.dp)
            ) {
                MusicItemImage(item, size = 120.dp)
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    item.name,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(20.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    OrderChoiceButton(
                        icon = InOrderIcon,
                        background = Color(0xFFE1F5FE),
                        label = "Der Reihe nach",
                        onClick = { onChoose(false) },
                        modifier = Modifier.weight(1f)
                    )
                    OrderChoiceButton(
                        icon = ShuffleIcon,
                        background = Color(0xFFFFF3E0),
                        label = "Durcheinander",
                        onClick = { onChoose(true) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
private fun OrderChoiceButton(
    icon: ImageVector,
    background: Color,
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Das Bild ist die eigentliche Botschaft — groß und bunt, der Text nur für Erwachsene
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(28.dp),
        colors = ButtonDefaults.buttonColors(containerColor = background, contentColor = Color(0xFF263238)),
        contentPadding = PaddingValues(12.dp),
        modifier = modifier.height(200.dp)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(icon, contentDescription = label, tint = Color.Unspecified, modifier = Modifier.size(132.dp))
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                label,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        }
    }
}
