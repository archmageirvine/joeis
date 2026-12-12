package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Small exact examples for the shared composition word algorithms.
 * @author Gregory Morse
 */
public class CompositionPatternsTest extends TestCase {

  public void testMonotonePatterns() {
    assertEquals(1, CompositionPatternCounts.basis(new int[0]));
    for (int n = 1; n <= 8; ++n) {
      final int[] increasing = new int[n];
      for (int j = 0; j < n; ++j) {
        increasing[j] = j + 2;
      }
      assertEquals(n + 1, CompositionPatternCounts.matched(increasing, false));
      assertEquals(n + 1, CompositionPatternCounts.matched(increasing, true));
      // The forbidden patterns are 11, 21 and the increasing word of length n+1.
      assertEquals(3, CompositionPatternCounts.basis(increasing));
    }
  }

  public void testShuffleFactors() {
    final int[] increasing = {1, 2};
    final int[] decreasing = {2, 1};
    assertEquals(1, CompositionLyndonCounts.length(increasing, false));
    assertEquals(2, CompositionLyndonCounts.length(increasing, true));
    assertEquals(2, CompositionLyndonCounts.length(decreasing, false));
    assertEquals(1, CompositionLyndonCounts.length(decreasing, true));
    assertEquals(Z.ONE, CompositionLyndonCounts.factorizations(increasing, false));
    assertEquals(Z.TWO, CompositionLyndonCounts.factorizations(increasing, true));
    assertEquals(Z.THREE, CompositionLyndonCounts.factorizations(new int[] {1, 1, 1}, false));
  }

  public void testNestedIdeals() {
    final CompositionShapeChains plane = new CompositionShapeChains(2);
    assertEquals(Z.THREE, plane.count(new int[] {3}));
    assertEquals(Z.THREE, plane.count(new int[] {1, 2}));
    assertEquals(Z.FOUR, plane.count(new int[] {2, 1}));
    final CompositionShapeChains solid = new CompositionShapeChains(3);
    assertEquals(Z.SIX, solid.count(new int[] {3}));
    assertEquals(Z.SIX, solid.count(new int[] {1, 2}));
    assertEquals(Z.NINE, solid.count(new int[] {2, 1}));
  }
}
