package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.a066.A066099;
import junit.framework.TestCase;

/**
 * Test composition ranks and scattered patterns including repeated parts.
 * @author Gregory Morse
 */
public class CompositionRankFilterTest extends TestCase {

  public void testCompositionRanks() {
    final Sequence parts = new A066099();
    assertEquals(0, CompositionRankFilter.composition(Z.ZERO).length);
    for (int k = 1; k < 1024; ++k) {
      final int[] decoded = CompositionRankFilter.composition(Z.valueOf(k));
      for (final int value : decoded) {
        assertEquals(value, parts.next().intValueExact());
      }
      assertEquals(Integer.SIZE - Integer.numberOfLeadingZeros(k), Arrays.stream(decoded).sum());
    }
  }

  public void testScatteredPatterns() {
    final int[] parts = {3, 1, 1, 3};
    assertTrue(CompositionRankFilter.containsPattern(parts, 1, 1, 2));
    assertTrue(CompositionRankFilter.containsPattern(parts, 2, 1, 1));
    assertTrue(CompositionRankFilter.containsPattern(parts, 2, 1, 2));
    assertFalse(CompositionRankFilter.containsPattern(parts, 1, 2, 1));
    assertFalse(CompositionRankFilter.containsPattern(parts, 1, 2, 2));
    assertFalse(CompositionRankFilter.containsPattern(parts, 2, 2, 1));
    assertFalse(CompositionRankFilter.isAntiRun(parts));
    assertTrue(CompositionRankFilter.isAntiRun(new int[] {3, 1, 3}));
  }
}
