package com.en1y.alias.data

import android.content.res.Resources
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.en1y.alias.R
import kotlinx.serialization.Serializable

@Serializable
enum class WordPack(private val titleId: Int, private val descriptionId: Int, private val wordsId: Int, private val formsId: Int) {
    Pack1(R.string.name1, R.string.description1, R.array.words1, R.array.forms1),
    Pack2(R.string.name2, R.string.description2, R.array.words2, R.array.forms2),
    Pack3(R.string.name3, R.string.description3, R.array.words3, R.array.forms3),
    Pack4(R.string.name4, R.string.description4, R.array.words4, R.array.forms4),
    Pack5(R.string.name5, R.string.description5, R.array.words5, R.array.forms5),
    Pack6(R.string.name6, R.string.description6, R.array.words6, R.array.forms6),
    Pack8(R.string.name8, R.string.description8, R.array.words8, 0),
    Pack7(R.string.name7, R.string.description7, 0, 0) {
        override fun words(res: Resources, forms: Boolean): List<String> = CustomWordPack.words
    };

    val title: String @Composable get() = stringResource(titleId)
    val description: String @Composable get() = stringResource(descriptionId)
    open fun words(res: Resources, forms: Boolean) =
        res.getStringArray(wordsId).asList() + if (forms && formsId != 0) res.getStringArray(formsId).asList() else emptyList()
}