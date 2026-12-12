package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.IntStream;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Exhaustive finite checks of standard composition transforms.
 * @author Gregory Morse
 */
public class CompositionPartsTest extends TestCase {

  public void testRankAndRunSums() {
    final Map<Z, Integer> preimages = new HashMap<>();
    for (int n = 0; n < 512; ++n) {
      final Z rank = Z.valueOf(n);
      final int[] parts = CompositionRankFilter.composition(rank);
      assertEquals(rank, CompositionParts.rank(parts));
      final Z condensed = CompositionParts.rank(CompositionParts.runSums(parts));
      preimages.merge(condensed, 1, Integer::sum);
    }
    for (int n = 0; n < 512; ++n) {
      final Z rank = Z.valueOf(n);
      final int[] parts = CompositionRankFilter.composition(rank);
      assertEquals(Z.valueOf(preimages.getOrDefault(rank, 0)), CompositionParts.divisorChoices(parts, true));
    }
  }

  public void testSubsequences() {
    for (int n = 0; n < 256; ++n) {
      final int[] parts = CompositionRankFilter.composition(Z.valueOf(n));
      final BitSet sums = new BitSet();
      final Set<List<Integer>> words = new HashSet<>();
      for (int selection = 0; selection < 1 << parts.length; ++selection) {
        int sum = 0;
        final List<Integer> word = new ArrayList<>();
        for (int j = 0; j < parts.length; ++j) {
          if ((selection & (1 << j)) != 0) {
            sum += parts[j];
            word.add(parts[j]);
          }
        }
        sums.set(sum);
        words.add(word);
      }
      assertEquals(sums.cardinality(), CompositionParts.subsetSums(parts).bitCount());
      assertEquals(sums.cardinality() == words.size(), CompositionParts.uniqueSubsequenceSums(parts));
      assertEquals(Z.valueOf(words.size()), CompositionParts.subsequences(parts));
    }
  }

  public void testRunLeadersAndPositions() {
    final int[] parts = {2, 2, 1, 1, 3, 2, 2};
    assertEquals("[2, 1, 3, 2]", Arrays.toString(CompositionParts.runLeaders(parts, CompositionParts.RunType.EQUAL)));
    assertEquals("[2, 2, 1, 2]", Arrays.toString(CompositionParts.runLeaders(parts, CompositionParts.RunType.UNEQUAL)));
    final int[] staircase = IntStream.rangeClosed(1, 150).toArray();
    assertEquals(150, CompositionParts.indexComparisons(staircase, c -> c == 0));
  }
}
