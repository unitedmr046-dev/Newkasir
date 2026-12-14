package com.iyonzkasir.data.local

import com.iyonzkasir.core.BusinessMode

data class CatalogTemplate(
    val modeId: String,
    val title: String,
    val buttonLabel: String,
    val categories: List<SembakoPresetCategory>,
    val items: List<SembakoPresetItem>,
    val trackStockDefault: Boolean = true
)

private val TEMPLATE_COLORS = listOf(
    "#E85D22", "#DC2626", "#7535B8", "#2F6FE4", "#0284C7", "#0E8A7D",
    "#1F7A4C", "#C8870A", "#EA580C", "#78716C", "#475569", "#D62B6B"
)

private fun parseTemplate(raw: String): List<SembakoPresetItem> =
    raw.lineSequence().mapNotNull { line ->
        val p = line.split("|").map { it.trim() }
        if (p.size != 5) null else SembakoPresetItem(
            name = p[1], categoryName = p[0],
            defaultSellPrice = p[2].toLongOrNull() ?: 0L,
            defaultCostPrice = p[3].toLongOrNull() ?: 0L,
            unit = p[4].ifBlank { "pcs" }
        )
    }.toList()

private fun templateOf(
    mode: BusinessMode, title: String, button: String, raw: String, trackStock: Boolean = true
): CatalogTemplate {
    val items = parseTemplate(raw)
    val cats = items.map { it.categoryName }.distinct().mapIndexed { i, name ->
        SembakoPresetCategory(name, TEMPLATE_COLORS[i % TEMPLATE_COLORS.size], "•")
    }
    return CatalogTemplate(mode.id, title, button, cats, items, trackStock)
}

object CatalogTemplates {
    val all: List<CatalogTemplate> by lazy {
        listOf(
            templateOf(BusinessMode.CULINARY_RESTO, "Template Menu Resto / Kafe", "Template Menu", TEMPLATE_RAW_RESTO, trackStock = false),
            templateOf(BusinessMode.CULINARY_CART, "Template Menu Gerobakan", "Template Menu", TEMPLATE_RAW_GEROBAKAN, trackStock = false),
            CatalogTemplate(
                BusinessMode.GROCERY.id, "Template Warung Sembako", "Sembako",
                SembakoPresetData.categories, SembakoPresetData.items
            ),
            templateOf(BusinessMode.MINIMARKET, "Template Minimarket", "Minimarket", TEMPLATE_RAW_MINIMARKET),
            templateOf(BusinessMode.GROSIR, "Template Grosiran / Agen", "Grosiran", TEMPLATE_RAW_GROSIR),
            templateOf(BusinessMode.BANGUNAN, "Template Toko Bangunan", "Bangunan", TEMPLATE_RAW_BANGUNAN),
            templateOf(BusinessMode.FASHION, "Template Fashion / Baju", "Fashion", TEMPLATE_RAW_FASHION),
            templateOf(BusinessMode.KONTER, "Template Konter Pulsa / HP", "Konter", TEMPLATE_RAW_KONTER, trackStock = false),
            templateOf(BusinessMode.SERVICE, "Template Laundry / Jasa", "Laundry / Jasa", TEMPLATE_RAW_JASA, trackStock = false),
            templateOf(BusinessMode.RETAIL, "Template Toko Retail", "Template Retail", TEMPLATE_RAW_MINIMARKET)
        )
    }

    // Template hanya untuk mode yang relevan. Custom boleh memilih semua
    // lewat pemilih template; mode lain tidak melihat template mode lain.
    fun forMode(modeId: String): CatalogTemplate? = all.firstOrNull { it.modeId == modeId }
}
