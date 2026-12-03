package com.fit321.fitui.v3.tokens

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import com.fit321.fitui.tokens.FitColors

/**
 * The app's three themes (issue #264). The look is the person's choice, not the role's:
 * [Graphite] and [Light] follow the phone, [Signature] — the teal canvas — is opt-in.
 */
enum class FitV3Look {
    Graphite,
    Light,
    Signature,
    ;

    val isDark: Boolean get() = this != Light
}

data class FitV3CanvasSpec(
    val baseStops: List<Pair<Float, Color>>,
    val glowStops: List<Pair<Float, Color>>,
    val glowCenterX: Float,
    val glowCenterY: Float,
    val glowRadius: Float,
)

data class FitV3Palette(
    val look: FitV3Look,
    val canvas: FitV3CanvasSpec,
    val chrome: Color,
    val headerCircleFill: Color,
    val headerCircleBorder: Color,
    val ringStops: List<Pair<Float, Color>>,
    val surface: Color,
    val surfaceHairline: Color,
    val surfaceLifted: Boolean,
    val raised: Color,
    val raisedOnCanvas: Color,
    /** `rgba(255,255,255,0.07)` — a lift so faint it reads as "yours, but not now". */
    val quietLift: Color,
    val stackedFace: Color,
    /** `box-shadow: 0 0 0 2px rgba(6,40,48,0.95)` — near-opaque, so stacked faces do not show through each other. */
    val stackedFaceRing: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val textTertiary: Color,
    val divider: Color,
    val ctaStops: List<Pair<Float, Color>>,
    val ctaLabel: Color,
    val ctaHighlight: Color,
    val ctaShadow: Color,
    val secondaryFill: Color,
    val secondaryBorder: Color,
    val material: Color,
    val materialEdge: Color,
    val snackbar: Color,
    val snackbarEdge: Color,
    val materialScrim: Color,
    val bar: Color,
    val pressed: Color,
    val disabled: Color,
    val selectedFill: Brush,
    val selectedBorder: Color,
    val segmentedSelected: Brush,
    val onBrandInk: Color,
    val control: Color,
    val avatarRing: Color,
    val textError: Color,
    val perimeterPlanned: Color,
    val perimeterAttention: Color,
    val attentionTint: Color,
    val badgeReviewInk: Color,
    val dashed: Color,
    val accentBadgeFill: Color,
    val accentBadgeInk: Color,
    val unreadFill: Color,
    val unreadInk: Color,
    val bubbleMine: Color,
    val destructiveTint: Color,
    val destructiveEdge: Color,
    val circleOutline: Color,
    val actionPrimaryLabel: Color,
    val strip: Color,
    val pickRing: Color,
    val txnIncomeFill: Color,
    val txnIncomeInk: Color,
    val txnNeutralFill: Color,
    val txnInfoFill: Color,
    val txnInfoInk: Color,
    val txnDangerFill: Color,
    val sheetHandle: Color,
    val clipPoster: Color,
    /** `.ob-return` — the "Setting up" strip on a real screen opened from onboarding. */
    val setupStripFill: Color,
    val setupStripEdge: Color,
    /** `.cd-pf-focus` — the ring that breathes around the slot a setup step fills. */
    val focusRing: Color,
    /** `.ob-w-art::before` — the glow behind a welcome showcase. */
    val showcaseGlow: Color,
    val disabledCtaFill: Color,
    val disabledCtaInk: Color,
    /** `.cd-j-plate` ink — on tinted the glyph is full white, not the secondary grey. */
    val plateInk: Color,
    /** `.cd-pf-ph` — a card slot's dashes, a notch brighter than an add row's. */
    val draftSlotEdge: Color,
    /** `.cd-pf-card` — the athlete-facing card sits a shade deeper than a panel. */
    val profileCardFill: Color,
    val profileCardEdge: Color,
    /** `.fit-navbar` on the rework canvas — a darkening pill with a hairline, floating. */
    val navbarFill: Color,
    val navbarEdge: Color,
    val navbarShadow: Color,
    val navbarIcon: Color,
    val navbarIconActive: Color,
    /** The ring that lifts `.fit-navbar-dot` off the icon under it. */
    val navbarDotRing: Color,
    /** `.fit-fab-scrim` — what the speed dial dims the screen with. */
    val fabScrim: Color,
    /** `.fit-fab-item` — a speed-dial pill: the ⋯ menu's glass on tinted, white on light. */
    val fabItemFill: Color,
    val fabItemEdge: Color,
    /** `.ms-tag.fam` — the Family tag on a family member's chat: pink on the rework, deeper on light. */
    val familyTagFill: Color = Color(0x33F06A8A),
    val familyTagInk: Color = Color(0xFFFF9DB3),
    /**
     * The accents as ink. Light moves each one step darker so text clears 4.5:1 on white and on
     * the light canvas (teal-700, blue-700, red-600, yellow-800, green-800); the dark looks keep
     * the bright ones. Read these, never `FitColors.Teal.t500` and friends, for anything that
     * carries the accent on a v3 surface.
     */
    val accent: Color = FitColors.Teal.t500,
    val accentBlue: Color = FitColors.Blue.b500,
    val danger: Color = FitColors.Red.r400,
    val warningInk: Color = FitColors.Yellow.y400,
    val successInk: Color = FitColors.Green.g500,
    /** A tick or count drawn on a solid accent fill: dark on the bright teal, white on teal-700. */
    val onAccent: Color = FitColors.Gray.g900,
    /** `inset 0 1px 0 rgba(255,255,255,0.9)` — light's glass cards catch light on their top edge. */
    val surfaceHighlight: Color = Color.Transparent,
    /** `.ms-n.calm` — a count that is not asking for anything. */
    val calmCountFill: Color = Color(0x1FFFFFFF),
    /** `.fit-navbar-item.active` — the selection wash on the dark looks, a neutral 6% on light. */
    val navbarActiveFill: Brush = FitColors.selectionGradient,
)

object FitV3Colors {

    /** Today's teal canvas, unchanged — opt-in since #264; "tinted" stopped meaning "coach". */
    val signature = FitV3Palette(
        look = FitV3Look.Signature,
        canvas = FitV3CanvasSpec(
            baseStops = listOf(
                0.00f to Color(0xFF0A5F68),
                0.22f to Color(0xFF084653),
                0.48f to Color(0xFF062E3B),
                0.72f to Color(0xFF05202A),
                1.00f to Color(0xFF04161D),
            ),
            glowStops = listOf(
                0.00f to Color(0x9900BED7),
                0.55f to Color(0x1A05E0A6),
                1.00f to Color.Transparent,
            ),
            glowCenterX = 0.5f,
            glowCenterY = -0.08f,
            glowRadius = 1.2f,
        ),
        chrome = Color.Transparent,
        headerCircleFill = Color(0x1AFFFFFF),
        headerCircleBorder = Color(0x2EFFFFFF),
        ringStops = listOf(0f to Color(0xFF00A7D0), 1f to Color(0xFF05E0A6)),
        surface = Color(0x47000000),
        surfaceHairline = Color(0x0FFFFFFF),
        surfaceLifted = false,
        raised = Color(0x24FFFFFF),
        raisedOnCanvas = Color(0x21FFFFFF),
        quietLift = Color(0x12FFFFFF),
        stackedFace = Color(0xFF2B5F6A),
        stackedFaceRing = Color(0xF2062830),
        textPrimary = Color(0xFFFFFFFF),
        textSecondary = Color(0xBDFFFFFF),
        textTertiary = Color(0x85FFFFFF),
        divider = Color(0x1AFFFFFF),
        ctaStops = listOf(
            0.00f to Color(0xFFFFFFFF),
            0.45f to Color(0xFFF3F7F8),
            1.00f to Color(0xFFE2EBEE),
        ),
        ctaLabel = Color(0xFF12161A),
        ctaHighlight = Color(0xF2FFFFFF),
        ctaShadow = Color(0x73000000),
        secondaryFill = Color(0x1AFFFFFF),
        secondaryBorder = Color(0x2EFFFFFF),
        material = Color(0xFF08242D),
        materialEdge = Color(0x24FFFFFF),
        snackbar = Color(0xE004161D),
        snackbarEdge = Color(0x24FFFFFF),
        materialScrim = Color(0x73020C10),
        bar = Color(0xE004161D),
        pressed = Color(0x0FFFFFFF),
        disabled = Color(0x1AFFFFFF),
        selectedFill = SolidColor(Color(0x2405E0A6)),
        selectedBorder = Color(0x7305E0A6),
        segmentedSelected = SolidColor(Color(0x29FFFFFF)),
        onBrandInk = Color(0xFFFFFFFF),
        control = Color(0x1AFFFFFF),
        avatarRing = Color(0x1FFFFFFF),
        textError = FitColors.Red.r400,
        perimeterPlanned = FitColors.Teal.t500.copy(alpha = 0.75f),
        perimeterAttention = FitColors.Yellow.y400,
        attentionTint = FitColors.Yellow.y600.copy(alpha = 0.10f),
        badgeReviewInk = FitColors.Gray.g900,
        dashed = Color(0x38FFFFFF),
        accentBadgeFill = FitColors.Teal.t500.copy(alpha = 0.15f),
        accentBadgeInk = FitColors.Teal.t500,
        unreadFill = FitColors.Gray.white,
        unreadInk = Color(0xFF0B2A2F),
        bubbleMine = Color(0x2EFFFFFF),
        destructiveTint = FitColors.Red.r400.copy(alpha = 0.22f),
        destructiveEdge = FitColors.Red.r400.copy(alpha = 0.45f),
        circleOutline = Color(0x4DFFFFFF),
        actionPrimaryLabel = Color(0xFFFFFFFF),
        strip = Color(0x2E000000),
        pickRing = FitColors.Gray.g500,
        txnIncomeFill = FitColors.Teal.t500.copy(alpha = 0.12f),
        txnIncomeInk = FitColors.Teal.t500,
        txnNeutralFill = Color(0x24757E87),
        txnInfoFill = FitColors.Blue.b500.copy(alpha = 0.12f),
        txnInfoInk = FitColors.Blue.b500,
        txnDangerFill = FitColors.Red.r400.copy(alpha = 0.12f),
        sheetHandle = Color(0x38FFFFFF),
        clipPoster = Color(0x47000000),
        setupStripFill = FitColors.Teal.t500.copy(alpha = 0.12f),
        setupStripEdge = FitColors.Teal.t500.copy(alpha = 0.30f),
        focusRing = FitColors.Teal.t500.copy(alpha = 0.28f),
        showcaseGlow = FitColors.Teal.t500.copy(alpha = 0.22f),
        disabledCtaFill = Color(0x24FFFFFF),
        disabledCtaInk = Color(0x73FFFFFF),
        plateInk = Color(0xFFFFFFFF),
        draftSlotEdge = Color(0x47FFFFFF),
        profileCardFill = Color(0x4D000000),
        profileCardEdge = Color(0x14FFFFFF),
        // The web pill darkens 30% over a backdrop blur. Android has no backdrop blur, so any
        // translucency lets the scrolled content read straight through: the pill is opaque.
        navbarFill = Color(0xFF04161D),
        navbarEdge = Color(0x14FFFFFF),
        navbarShadow = Color(0x66000000),
        navbarIcon = FitColors.Gray.g300,
        navbarIconActive = FitColors.Gray.white,
        navbarDotRing = Color(0x59000000),
        fabScrim = Color(0x8C000000),
        fabItemFill = Color(0xDB08242D),
        fabItemEdge = Color(0x14FFFFFF),
    )

    /**
     * `.k-canvas-graphite` — the Signature recipe on a neutral graphite canvas. Only the canvas
     * and the opaque fills that were cut from the teal canvas change; every alpha stays.
     */
    val graphite = signature.copy(
        look = FitV3Look.Graphite,
        canvas = FitV3CanvasSpec(
            baseStops = listOf(
                0.00f to Color(0xFF2C323B),
                0.22f to Color(0xFF22272E),
                0.48f to Color(0xFF191D22),
                0.72f to Color(0xFF121519),
                1.00f to Color(0xFF0D0F12),
            ),
            glowStops = listOf(
                0.00f to Color(0x66A0AFC8),
                0.55f to Color(0x147887A0),
                1.00f to Color.Transparent,
            ),
            glowCenterX = 0.5f,
            glowCenterY = -0.08f,
            glowRadius = 1.2f,
        ),
        stackedFace = Color(0xFF454A52),
        stackedFaceRing = Color(0xF2191D22),
        material = Color(0xFF1B1F25),
        snackbar = Color(0xE00D0F12),
        materialScrim = Color(0x73050607),
        bar = Color(0xE00D0F12),
        unreadInk = Color(0xFF12161A),
        navbarFill = Color(0xFF0D0F12),
        fabItemFill = Color(0xDB1B1F25),
    )

    /**
     * `.k-gl.k-gl-glass` — depth by lifting: 80% white cards with a top highlight and a soft
     * two-layer shadow on a cool canvas that falls from #F2F2F7, a graphite CTA, and every
     * accent one step darker. Android has no backdrop blur, so what floats over content
     * (navbar, sheets, FAB items) is near-opaque instead of 82–92% glass.
     */
    val light = FitV3Palette(
        look = FitV3Look.Light,
        canvas = FitV3CanvasSpec(
            baseStops = listOf(
                0.00f to Color(0xFFF2F2F7),
                0.35f to Color(0xFFE9EAEF),
                0.70f to Color(0xFFDFE1E7),
                1.00f to Color(0xFFD2D6DD),
            ),
            glowStops = listOf(0f to Color.Transparent, 1f to Color.Transparent),
            glowCenterX = 0.5f,
            glowCenterY = 0f,
            glowRadius = 1.2f,
        ),
        chrome = Color(0xFFF2F2F7),
        headerCircleFill = Color(0xCCFFFFFF),
        headerCircleBorder = Color.Transparent,
        ringStops = listOf(0f to Color(0xFF00A7D0), 1f to Color(0xFF05E0A6)),
        surface = Color(0xCCFFFFFF),
        surfaceHairline = Color.Transparent,
        surfaceLifted = true,
        familyTagFill = Color(0x24F06A8A),
        familyTagInk = Color(0xFFC0335A),
        raised = Color(0x1212161A),
        raisedOnCanvas = Color(0xCCFFFFFF),
        quietLift = Color(0x0A12161A),
        stackedFace = Color(0xFFE4E7EC),
        stackedFaceRing = Color(0xFFF7F8FA),
        textPrimary = Color(0xFF12161A),
        textSecondary = FitColors.Gray.g700,
        textTertiary = FitColors.Gray.g600,
        divider = Color(0x1412161A),
        ctaStops = listOf(
            0.00f to Color(0xFF3A414B),
            0.55f to Color(0xFF232830),
            1.00f to Color(0xFF171B20),
        ),
        ctaLabel = FitColors.Gray.white,
        ctaHighlight = Color(0x2EFFFFFF),
        ctaShadow = Color(0x3812161A),
        secondaryFill = FitColors.Gray.white,
        secondaryBorder = Color(0x1A12161A),
        material = Color(0xFFFAFBFC),
        materialEdge = Color.Transparent,
        snackbar = FitColors.Gray.black,
        snackbarEdge = Color(0x0FFFFFFF),
        materialScrim = Color(0x4712161A),
        bar = Color(0xFFF2F2F7),
        pressed = Color(0x0A12161A),
        disabled = Color(0x0F12161A),
        selectedFill = SolidColor(FitColors.Teal.t700.copy(alpha = 0.10f)),
        selectedBorder = FitColors.Teal.t700,
        segmentedSelected = SolidColor(FitColors.Gray.white),
        onBrandInk = FitColors.Blue.b700,
        control = Color(0x1412161A),
        avatarRing = Color.Transparent,
        textError = FitColors.Red.r600,
        perimeterPlanned = FitColors.Teal.t700,
        perimeterAttention = Color(0xFFB8740F),
        attentionTint = FitColors.Yellow.y600.copy(alpha = 0.14f),
        badgeReviewInk = FitColors.Gray.g900,
        dashed = Color(0x3312161A),
        accentBadgeFill = FitColors.Teal.t600.copy(alpha = 0.14f),
        accentBadgeInk = FitColors.Teal.t700,
        unreadFill = FitColors.Teal.t600.copy(alpha = 0.16f),
        unreadInk = FitColors.Teal.t700,
        bubbleMine = FitColors.Teal.t600.copy(alpha = 0.14f),
        destructiveTint = FitColors.Red.r600.copy(alpha = 0.10f),
        destructiveEdge = FitColors.Red.r600.copy(alpha = 0.30f),
        circleOutline = Color(0x4D12161A),
        actionPrimaryLabel = FitColors.Blue.b700,
        strip = Color(0x0A12161A),
        pickRing = FitColors.Gray.g400,
        txnIncomeFill = FitColors.Teal.t600.copy(alpha = 0.12f),
        txnIncomeInk = FitColors.Teal.t700,
        txnNeutralFill = Color(0x1212161A),
        txnInfoFill = FitColors.Blue.b500.copy(alpha = 0.12f),
        txnInfoInk = FitColors.Blue.b700,
        txnDangerFill = FitColors.Red.r600.copy(alpha = 0.10f),
        sheetHandle = Color(0x2612161A),
        clipPoster = FitColors.Gray.white,
        setupStripFill = FitColors.Teal.t600.copy(alpha = 0.10f),
        setupStripEdge = FitColors.Teal.t700.copy(alpha = 0.35f),
        focusRing = FitColors.Teal.t700.copy(alpha = 0.30f),
        showcaseGlow = FitColors.Teal.t500.copy(alpha = 0.14f),
        disabledCtaFill = Color(0x1412161A),
        disabledCtaInk = FitColors.Gray.g500,
        plateInk = Color(0xFF2C323B),
        draftSlotEdge = Color(0x3312161A),
        profileCardFill = Color(0xCCFFFFFF),
        profileCardEdge = Color.Transparent,
        navbarFill = Color(0xF5FFFFFF),
        navbarEdge = Color(0x0F12161A),
        navbarShadow = Color(0x1A12161A),
        navbarIcon = Color(0xFF757E87),
        navbarIconActive = Color(0xFF12161A),
        navbarDotRing = FitColors.Gray.white,
        fabScrim = Color(0x4712161A),
        fabItemFill = Color(0xF5FFFFFF),
        fabItemEdge = Color.Transparent,
        accent = FitColors.Teal.t700,
        accentBlue = FitColors.Blue.b700,
        danger = FitColors.Red.r600,
        warningInk = FitColors.Yellow.y800,
        successInk = FitColors.Green.g800,
        onAccent = FitColors.Gray.white,
        surfaceHighlight = Color(0xE6FFFFFF),
        calmCountFill = Color(0x1212161A),
        navbarActiveFill = SolidColor(Color(0x0F12161A)),
    )

    val pickTick = Color(0xFF06251F)

    val clipScrim = Color(0x73000000)
    /** `.cd-sp-thumb` — just enough shade that the white play glyph reads on a pale frame. */
    val clipThumbScrim = Color(0x1F000000)
    /** `.cd-sp-step` — teal-500 at 50%, the step number's ring. */
    val stepBadgeRing = Color(0x8005E0A6)
    val clipPlayFill = Color(0xEBFFFFFF)
    val clipPlayInk = Color(0xFF12161A)

    fun of(look: FitV3Look): FitV3Palette = when (look) {
        FitV3Look.Graphite -> graphite
        FitV3Look.Light -> light
        FitV3Look.Signature -> signature
    }
}
