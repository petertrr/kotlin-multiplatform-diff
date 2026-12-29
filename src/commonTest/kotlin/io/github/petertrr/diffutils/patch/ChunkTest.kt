/*
 * Copyright 2024 Peter Trifanov.
 * Copyright 2021 java-diff-utils.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 * This file has been modified by Peter Trifanov when porting from Java to Kotlin.
 */
package io.github.petertrr.diffutils.patch

import io.github.petertrr.diffutils.patch.VerifyChunk.CONTENT_DOES_NOT_MATCH_TARGET
import io.github.petertrr.diffutils.patch.VerifyChunk.OK
import io.github.petertrr.diffutils.patch.VerifyChunk.POSITION_OUT_OF_TARGET
import kotlin.test.Test
import kotlin.test.assertEquals

class ChunkTest {
    @Test
    fun verifyChunk() {
        val chunk = Chunk(7, "test".toChars())

        // Normal check
        assertEquals(OK, chunk.verifyChunk("prefix test suffix".toChars()))
        assertEquals(CONTENT_DOES_NOT_MATCH_TARGET, chunk.verifyChunk("prefix  es  suffix".toChars()))
    }

    @Test
    fun verifyChunkAtTargetBoundaries() {
        val target = listOf("a", "b")

        assertEquals(OK, Chunk(1, listOf("b")).verifyChunk(target))
        assertEquals(OK, Chunk<String>(2, emptyList()).verifyChunk(target))
        assertEquals(POSITION_OUT_OF_TARGET, Chunk(1, listOf("b", "c")).verifyChunk(target))
        assertEquals(POSITION_OUT_OF_TARGET, Chunk(2, listOf("c")).verifyChunk(target))
        assertEquals(POSITION_OUT_OF_TARGET, Chunk(-1, listOf("a")).verifyChunk(target))
    }

    private fun String.toChars(): List<Char> =
        toCharArray().toList()
}
