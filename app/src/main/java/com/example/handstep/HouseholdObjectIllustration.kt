package com.example.handstep

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import kotlin.math.min

private val Outline = Color(0xFF24464F)
private val Steel = Color(0xFFB7C9CC)
private val SteelLight = Color(0xFFE7EFF0)
private val Ceramic = Color(0xFF4A9A94)
private val CeramicLight = Color(0xFFB9DED4)
private val Warm = Color(0xFFE2A15D)
private val Wood = Color(0xFFB7773D)

@Composable
internal fun HouseholdObjectIllustration(name: String) {
    Canvas(
        modifier = Modifier
            .size(180.dp)
            .semantics { contentDescription = name }
    ) {
        val unit = min(size.width, size.height) / 180f
        when (name) {
            "Kettle" -> drawKettle(unit)
            "Fork" -> drawFork(unit)
            "Plate" -> drawPlate(unit)
            "Socks" -> drawSocks(unit)
            "Gloves" -> drawGloves(unit)
            "Oven mitt" -> drawOvenMitt(unit)
            "Wooden spoon" -> drawWoodenSpoon(unit)
            "Tongs" -> drawTongs(unit)
            "Drinking glass" -> drawCup(unit)
            "Mug" -> drawMug(unit)
            "Bell" -> drawBell(unit)
            "Light switch" -> drawLightSwitch(unit)
            "Coat" -> drawCoat(unit)
            "Jacket" -> drawJacket(unit)
            "Slippers" -> drawSlippers(unit)
        }
    }
}

private fun DrawScope.drawKettle(u: Float) {
    val stroke = 5f * u
    // Modern electric kettle: jug body, rear handle, short pouring spout, and powered base.
    val body = path(u, 54f to 65f, 117f to 65f, 126f to 79f, 121f to 126f, 110f to 140f, 64f to 140f, 53f to 126f, 48f to 82f)
    drawPath(body, CeramicLight)
    drawPath(body, Outline, style = Stroke(stroke, join = StrokeJoin.Round))

    val handle = path(u, 118f to 75f, 139f to 74f, 147f to 88f, 144f to 119f, 128f to 129f, 125f to 116f, 134f to 108f, 135f to 91f, 126f to 89f)
    drawPath(handle, Color.White)
    drawPath(handle, Outline, style = Stroke(stroke, join = StrokeJoin.Round))

    val spout = path(u, 54f to 77f, 35f to 65f, 42f to 89f, 56f to 101f)
    drawPath(spout, CeramicLight)
    drawPath(spout, Outline, style = Stroke(stroke, join = StrokeJoin.Round))
    drawLine(Outline, Offset(36f * u, 64f * u), Offset(43f * u, 67f * u), 4f * u, cap = StrokeCap.Round)

    drawRoundRect(Wood, Offset(74f * u, 53f * u), Size(36f * u, 11f * u), androidx.compose.ui.geometry.CornerRadius(5f * u))
    drawRoundRect(Outline, Offset(74f * u, 53f * u), Size(36f * u, 11f * u), androidx.compose.ui.geometry.CornerRadius(5f * u), style = Stroke(3f * u))
    drawLine(Color.White, Offset(62f * u, 93f * u), Offset(114f * u, 93f * u), 3f * u)
    drawRoundRect(Outline, Offset(82f * u, 119f * u), Size(16f * u, 8f * u), androidx.compose.ui.geometry.CornerRadius(4f * u))

    drawRoundRect(Steel, Offset(54f * u, 139f * u), Size(71f * u, 9f * u), androidx.compose.ui.geometry.CornerRadius(4f * u))
    drawRoundRect(Outline, Offset(54f * u, 139f * u), Size(71f * u, 9f * u), androidx.compose.ui.geometry.CornerRadius(4f * u), style = Stroke(3f * u))
    drawLine(Outline, Offset(72f * u, 151f * u), Offset(108f * u, 151f * u), 4f * u, cap = StrokeCap.Round)
}

private fun DrawScope.drawFork(u: Float) {
    val handle = path(u, 83f to 83f, 97f to 83f, 101f to 151f, 90f to 164f, 79f to 151f)
    drawPath(handle, Steel)
    drawPath(handle, Outline, style = Stroke(4f * u, cap = StrokeCap.Round, join = StrokeJoin.Round))

    // A recognizable fork head: four separate tapered tines with open gaps between them.
    drawLine(Outline, Offset(76f * u, 36f * u), Offset(76f * u, 76f * u), 5f * u, cap = StrokeCap.Round)
    drawLine(Outline, Offset(85f * u, 34f * u), Offset(85f * u, 76f * u), 5f * u, cap = StrokeCap.Round)
    drawLine(Outline, Offset(95f * u, 34f * u), Offset(95f * u, 76f * u), 5f * u, cap = StrokeCap.Round)
    drawLine(Outline, Offset(104f * u, 36f * u), Offset(104f * u, 76f * u), 5f * u, cap = StrokeCap.Round)
    drawPath(
        path(u, 73f to 73f, 107f to 73f, 105f to 83f, 99f to 89f, 81f to 89f, 75f to 83f),
        Steel
    )
    drawPath(
        path(u, 73f to 73f, 107f to 73f, 105f to 83f, 99f to 89f, 81f to 89f, 75f to 83f),
        Outline,
        style = Stroke(4f * u, join = StrokeJoin.Round)
    )
}

private fun DrawScope.drawPlate(u: Float) {
    drawOval(CeramicLight, Offset(25f * u, 51f * u), Size(130f * u, 80f * u))
    drawOval(Outline, Offset(25f * u, 51f * u), Size(130f * u, 80f * u), style = Stroke(5f * u))
    drawOval(Color.White, Offset(45f * u, 62f * u), Size(90f * u, 56f * u))
    drawOval(Outline.copy(alpha = 0.65f), Offset(45f * u, 62f * u), Size(90f * u, 56f * u), style = Stroke(3f * u))
}

private fun DrawScope.drawSocks(u: Float) {
    val left = path(u, 48f to 35f, 78f to 35f, 78f to 95f, 97f to 112f, 91f to 139f, 47f to 139f, 40f to 123f, 54f to 104f)
    val right = path(u, 101f to 35f, 131f to 35f, 131f to 95f, 150f to 112f, 143f to 139f, 99f to 139f, 92f to 123f, 107f to 104f)
    drawPath(left, CeramicLight); drawPath(left, Outline, style = Stroke(4f * u, join = StrokeJoin.Round))
    drawPath(right, Warm); drawPath(right, Outline, style = Stroke(4f * u, join = StrokeJoin.Round))
    drawLine(Outline, Offset(50f * u, 53f * u), Offset(76f * u, 53f * u), 4f * u, cap = StrokeCap.Round)
    drawLine(Outline, Offset(103f * u, 53f * u), Offset(129f * u, 53f * u), 4f * u, cap = StrokeCap.Round)
}

private fun DrawScope.drawGloves(u: Float) {
    drawGlove(31f, CeramicLight, u)
    drawGlove(93f, Warm, u)
}

private fun DrawScope.drawGlove(xOffset: Float, color: Color, u: Float) {
    val glove = path(
        u,
        (xOffset + 14f) to 127f, (xOffset + 14f) to 74f,
        (xOffset + 14f) to 59f, (xOffset + 24f) to 58f,
        (xOffset + 27f) to 79f, (xOffset + 31f) to 43f,
        (xOffset + 42f) to 44f, (xOffset + 43f) to 78f,
        (xOffset + 48f) to 50f, (xOffset + 59f) to 53f,
        (xOffset + 56f) to 82f, (xOffset + 63f) to 65f,
        (xOffset + 73f) to 71f, (xOffset + 67f) to 102f,
        (xOffset + 66f) to 130f, (xOffset + 55f) to 143f,
        (xOffset + 27f) to 143f
    )
    drawPath(glove, color)
    drawPath(glove, Outline, style = Stroke(4f * u, join = StrokeJoin.Round))
}

private fun DrawScope.drawOvenMitt(u: Float) {
    val mitt = path(u, 61f to 135f, 54f to 122f, 52f to 87f, 45f to 65f, 49f to 49f, 59f to 44f, 69f to 60f, 70f to 39f, 84f to 35f, 91f to 57f, 97f to 39f, 112f to 43f, 113f to 68f, 120f to 58f, 133f to 65f, 126f to 91f, 125f to 124f, 111f to 140f)
    drawPath(mitt, Warm)
    drawPath(mitt, Outline, style = Stroke(5f * u, join = StrokeJoin.Round))
    drawRoundRect(Ceramic, Offset(56f * u, 119f * u), Size(66f * u, 22f * u), androidx.compose.ui.geometry.CornerRadius(5f * u))
    drawRoundRect(Outline, Offset(56f * u, 119f * u), Size(66f * u, 22f * u), androidx.compose.ui.geometry.CornerRadius(5f * u), style = Stroke(4f * u))
    drawLine(Color.White.copy(alpha = 0.75f), Offset(66f * u, 126f * u), Offset(112f * u, 126f * u), 2f * u)
}

private fun DrawScope.drawWoodenSpoon(u: Float) {
    drawRoundRect(Wood, Offset(83f * u, 68f * u), Size(15f * u, 91f * u), androidx.compose.ui.geometry.CornerRadius(8f * u))
    drawRoundRect(Outline, Offset(83f * u, 68f * u), Size(15f * u, 91f * u), androidx.compose.ui.geometry.CornerRadius(8f * u), style = Stroke(4f * u))
    drawOval(Wood, Offset(57f * u, 35f * u), Size(68f * u, 55f * u))
    drawOval(Outline, Offset(57f * u, 35f * u), Size(68f * u, 55f * u), style = Stroke(4f * u))
    drawOval(Color(0xFFDDA66D), Offset(70f * u, 46f * u), Size(42f * u, 31f * u))
}

private fun DrawScope.drawTongs(u: Float) {
    drawPath(path(u, 71f to 137f, 78f to 102f, 70f to 73f, 58f to 45f, 64f to 37f, 82f to 60f, 96f to 92f, 105f to 134f), SteelLight)
    drawPath(path(u, 71f to 137f, 78f to 102f, 70f to 73f, 58f to 45f, 64f to 37f, 82f to 60f, 96f to 92f, 105f to 134f), Outline, style = Stroke(5f * u, cap = StrokeCap.Round, join = StrokeJoin.Round))
    drawPath(path(u, 105f to 134f, 104f to 99f, 112f to 70f, 126f to 43f, 135f to 47f, 127f to 77f, 119f to 106f, 105f to 137f), SteelLight)
    drawPath(path(u, 105f to 134f, 104f to 99f, 112f to 70f, 126f to 43f, 135f to 47f, 127f to 77f, 119f to 106f, 105f to 137f), Outline, style = Stroke(5f * u, cap = StrokeCap.Round, join = StrokeJoin.Round))
    drawCircle(Warm, 9f * u, Offset(104f * u, 136f * u))
    drawCircle(Outline, 9f * u, Offset(104f * u, 136f * u), style = Stroke(3f * u))
}

private fun DrawScope.drawCup(u: Float) {
    val glass = path(u, 49f to 53f, 131f to 53f, 120f to 132f, 106f to 145f, 74f to 145f, 60f to 132f)
    drawPath(glass, CeramicLight)
    drawPath(glass, Outline, style = Stroke(5f * u, join = StrokeJoin.Round))
    drawLine(Color.White, Offset(60f * u, 68f * u), Offset(120f * u, 68f * u), 3f * u)
}

private fun DrawScope.drawMug(u: Float) {
    drawPath(path(u, 119f to 75f, 144f to 75f, 149f to 87f, 145f to 112f, 125f to 116f), color = Color.Transparent, style = Stroke(8f * u, cap = StrokeCap.Round, join = StrokeJoin.Round))
    drawPath(path(u, 119f to 75f, 144f to 75f, 149f to 87f, 145f to 112f, 125f to 116f), color = Outline, style = Stroke(6f * u, cap = StrokeCap.Round, join = StrokeJoin.Round))
    val mug = path(u, 48f to 56f, 126f to 56f, 119f to 133f, 107f to 145f, 68f to 145f, 56f to 133f)
    drawPath(mug, Ceramic)
    drawPath(mug, Outline, style = Stroke(5f * u, join = StrokeJoin.Round))
    drawLine(Color.White.copy(alpha = 0.8f), Offset(59f * u, 68f * u), Offset(116f * u, 68f * u), 3f * u)
}

private fun DrawScope.drawBell(u: Float) {
    val dome = path(u, 46f to 113f, 51f to 91f, 62f to 78f, 78f to 68f, 82f to 57f, 98f to 57f, 102f to 68f, 118f to 78f, 129f to 91f, 134f to 113f)
    drawPath(dome, Warm)
    drawPath(dome, Outline, style = Stroke(5f * u, join = StrokeJoin.Round))
    drawRoundRect(Ceramic, Offset(39f * u, 112f * u), Size(102f * u, 15f * u), androidx.compose.ui.geometry.CornerRadius(7f * u))
    drawRoundRect(Outline, Offset(39f * u, 112f * u), Size(102f * u, 15f * u), androidx.compose.ui.geometry.CornerRadius(7f * u), style = Stroke(4f * u))
    drawCircle(Outline, 7f * u, Offset(90f * u, 50f * u))
    drawLine(Outline, Offset(90f * u, 50f * u), Offset(90f * u, 43f * u), 4f * u, cap = StrokeCap.Round)
}

private fun DrawScope.drawLightSwitch(u: Float) {
    drawRoundRect(Color(0xFFF3F5F2), Offset(48f * u, 23f * u), Size(84f * u, 134f * u), androidx.compose.ui.geometry.CornerRadius(12f * u))
    drawRoundRect(Outline, Offset(48f * u, 23f * u), Size(84f * u, 134f * u), androidx.compose.ui.geometry.CornerRadius(12f * u), style = Stroke(5f * u))
    drawRoundRect(Color.White, Offset(66f * u, 45f * u), Size(48f * u, 91f * u), androidx.compose.ui.geometry.CornerRadius(10f * u))
    drawRoundRect(Outline, Offset(66f * u, 45f * u), Size(48f * u, 91f * u), androidx.compose.ui.geometry.CornerRadius(10f * u), style = Stroke(3f * u))
    drawRoundRect(Ceramic, Offset(76f * u, 63f * u), Size(28f * u, 50f * u), androidx.compose.ui.geometry.CornerRadius(8f * u))
    drawCircle(Color.White, 3f * u, Offset(90f * u, 76f * u))
}

private fun DrawScope.drawCoat(u: Float) {
    val coat = path(u, 68f to 37f, 82f to 29f, 98f to 29f, 112f to 37f, 132f to 49f, 122f to 72f, 112f to 65f, 114f to 151f, 66f to 151f, 68f to 65f, 58f to 72f, 48f to 49f)
    drawPath(coat, Ceramic)
    drawPath(coat, Outline, style = Stroke(5f * u, join = StrokeJoin.Round))
    drawLine(Color.White, Offset(90f * u, 40f * u), Offset(90f * u, 147f * u), 3f * u)
    drawPath(path(u, 71f to 36f, 90f to 62f, 109f to 36f), Color(0xFFB9DED4))
    for (y in listOf(79f, 99f, 119f)) drawCircle(Outline, 2.5f * u, Offset(96f * u, y * u))
    drawLine(Outline.copy(alpha = 0.7f), Offset(72f * u, 106f * u), Offset(84f * u, 106f * u), 2f * u)
    drawLine(Outline.copy(alpha = 0.7f), Offset(96f * u, 106f * u), Offset(108f * u, 106f * u), 2f * u)
}

private fun DrawScope.drawJacket(u: Float) {
    val jacket = path(u, 70f to 40f, 83f to 32f, 97f to 32f, 110f to 40f, 136f to 52f, 126f to 82f, 111f to 73f, 113f to 139f, 67f to 139f, 69f to 73f, 54f to 82f, 44f to 52f)
    drawPath(jacket, Warm)
    drawPath(jacket, Outline, style = Stroke(5f * u, join = StrokeJoin.Round))
    drawLine(Outline, Offset(90f * u, 43f * u), Offset(90f * u, 136f * u), 4f * u)
    drawPath(path(u, 72f to 38f, 89f to 62f, 108f to 38f), Color(0xFFFFD29A))
    for (y in listOf(82f, 101f, 120f)) drawLine(Color.White, Offset(82f * u, y * u), Offset(86f * u, y * u), 2f * u)
    drawLine(Outline.copy(alpha = 0.7f), Offset(71f * u, 103f * u), Offset(82f * u, 103f * u), 2f * u)
    drawLine(Outline.copy(alpha = 0.7f), Offset(98f * u, 103f * u), Offset(109f * u, 103f * u), 2f * u)
}

private fun DrawScope.drawSlippers(u: Float) {
    drawPath(path(u, 33f to 111f, 38f to 83f, 51f to 57f, 66f to 47f, 78f to 60f, 73f to 101f, 62f to 134f, 42f to 139f), CeramicLight)
    drawPath(path(u, 33f to 111f, 38f to 83f, 51f to 57f, 66f to 47f, 78f to 60f, 73f to 101f, 62f to 134f, 42f to 139f), Outline, style = Stroke(5f * u, join = StrokeJoin.Round))
    drawPath(path(u, 96f to 111f, 101f to 83f, 114f to 57f, 129f to 47f, 141f to 60f, 136f to 101f, 125f to 134f, 105f to 139f), Warm)
    drawPath(path(u, 96f to 111f, 101f to 83f, 114f to 57f, 129f to 47f, 141f to 60f, 136f to 101f, 125f to 134f, 105f to 139f), Outline, style = Stroke(5f * u, join = StrokeJoin.Round))
    drawPath(path(u, 46f to 83f, 57f to 72f, 68f to 83f), color = Color.Transparent, style = Stroke(5f * u, cap = StrokeCap.Round))
    drawPath(path(u, 109f to 83f, 120f to 72f, 131f to 83f), color = Color.Transparent, style = Stroke(5f * u, cap = StrokeCap.Round))
}

private fun path(unit: Float, vararg points: Pair<Float, Float>): Path = Path().apply {
    points.forEachIndexed { index, (x, y) ->
        if (index == 0) moveTo(x * unit, y * unit) else lineTo(x * unit, y * unit)
    }
    close()
}
