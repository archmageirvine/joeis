package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.z.Z;

/**
 * Multisets of blocks arising from set partitions of composition positions.
 * @author Gregory Morse
 */
public final class CompositionMultisetCounts {
  private CompositionMultisetCounts() {
  }

  private static void collect(final int[] word, final int position, final List<List<Integer>> blocks,
                              final Set<List<Z>> results, final boolean types) {
    if (position == word.length) {
      final List<Z> encoding = new ArrayList<>(blocks.size());
      for (final List<Integer> block : blocks) {
        final int[] entries = block.stream().mapToInt(Integer::intValue).toArray();
        encoding.add(CompositionParts.rank(types ? CompositionParts.runLengths(entries) : entries));
      }
      Collections.sort(encoding);
      results.add(encoding);
    } else {
      // Start a block only after the first positions of all earlier blocks.
      for (int j = 0; j < blocks.size(); ++j) {
        final List<Integer> block = blocks.get(j);
        block.add(word[position]);
        collect(word, position + 1, blocks, results, types);
        block.remove(block.size() - 1);
      }
      final List<Integer> newBlock = new ArrayList<>();
      newBlock.add(word[position]);
      blocks.add(newBlock);
      collect(word, position + 1, blocks, results, types);
      blocks.remove(blocks.size() - 1);
    }
  }

  /**
   * Count distinct multisets of words or of normalized multiset block types.
   * @param parts composition parts
   * @param types use part multiplicities and replace each block by its type
   * @return the number of multisets
   */
  public static Z count(final int[] parts, final boolean types) {
    final int[] word;
    if (types) {
      word = new int[Arrays.stream(parts).sum()];
      int used = 0;
      for (int j = 0; j < parts.length; ++j) {
        Arrays.fill(word, used, used + parts[j], j + 1);
        used += parts[j];
      }
    } else {
      word = parts;
    }
    final Set<List<Z>> results = new HashSet<>();
    collect(word, 0, new ArrayList<>(), results, types);
    return Z.valueOf(results.size());
  }
}
