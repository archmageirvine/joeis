package irvine.oeis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.a357.A357489;
import junit.framework.TestCase;

/**
 * Tests for standard-composition transforms and the sparse triple family.
 * @author Gregory Morse
 */
public class CompositionTransformTest extends TestCase {

  public void testRunTransforms() {
    final int[] parts = {2, 2, 1, 1, 1, 3, 2, 2};
    assertTrue(java.util.Arrays.equals(new int[] {2, 3, 1, 2}, CompositionRunFilter.measure(parts, false)));
    assertTrue(java.util.Arrays.equals(new int[] {4, 3, 3, 4}, CompositionRunFilter.measure(parts, true)));
    assertFalse(CompositionRunFilter.distinctRuns(parts));
    assertTrue(CompositionRunFilter.matchesRunLengths(new int[] {2, 2}, false, true));
    final int[] witness = {2, 2, 1, 1, 3, 2, 1, 1, 2};
    assertTrue(CompositionRunFilter.matchesRunLengths(witness, false, false));
    assertFalse(CompositionRunFilter.matchesRunLengths(witness, true, false));
    assertTrue(CompositionRunFilter.singleRunSum(new int[] {2, 1, 1}));
    assertTrue(CompositionRunFilter.rucksack(new int[] {1, 2, 1}));
    assertFalse(CompositionRunFilter.rucksack(new int[] {1, 1, 2}));
    assertTrue(CompositionRunFilter.collapsible(new int[] {1, 1, 1, 3, 2, 1, 1, 2}));
    assertFalse(CompositionRunFilter.collapsible(new int[] {2, 1}));
  }

  public void testWordPredicates() {
    assertTrue(CompositionWordFilter.cyclicExtreme(new int[] {1, 1, 2}, false, false, true));
    assertFalse(CompositionWordFilter.cyclicExtreme(new int[] {1, 1, 2}, true, false, true));
    assertTrue(CompositionWordFilter.cyclicExtreme(new int[] {1, 2, 1, 2}, false, false, false));
    assertFalse(CompositionWordFilter.cyclicExtreme(new int[] {1, 2, 1, 2}, false, false, true));
    assertTrue(CompositionWordFilter.equalSplit(new int[] {1, 3, 4}));
    assertFalse(CompositionWordFilter.equalSplit(new int[] {1, 2, 5}));
    assertTrue(CompositionWordFilter.dashedPattern(new int[] {1, 4, 3}, false));
    assertFalse(CompositionWordFilter.dashedPattern(new int[] {1, 4, 3}, true));
    assertFalse(CompositionWordFilter.dashedPattern(new int[] {1, 4, 1, 3}, false));
  }

  public void testSparseTripleRanks() {
    final Sequence seq = new A357489();
    for (int n = 1; n <= 35; ++n) {
      final List<Z> expected = new ArrayList<>();
      for (int w = 1; w < n - 1; ++w) {
        for (int x = 1; x < n - w; ++x) {
          final int y = n - w - x;
          if (2 * w == 3 * x + 4 * y) {
            expected.add(Z.ZERO.setBit(n - 1).setBit(x + y - 1).setBit(y - 1));
          }
        }
      }
      Collections.sort(expected);
      for (final Z rank : expected) {
        assertEquals(rank, seq.next());
      }
    }
  }
}
