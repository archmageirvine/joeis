package irvine.oeis;

import junit.framework.TestCase;

/**
 * Tests for order and arithmetic statistics of compositions.
 * @author Gregory Morse
 */
public class CompositionStatisticFilterTest extends TestCase {

  public void testOrder() {
    assertTrue(CompositionStatisticFilter.ordered(new int[] {4, 7, 3, 4, 2}, 2, false));
    assertFalse(CompositionStatisticFilter.ordered(new int[] {4, 7, 3, 5, 2}, 2, false));
    assertTrue(CompositionStatisticFilter.unimodal(new int[] {2, 4, 4, 3}, true));
    assertTrue(CompositionStatisticFilter.unimodal(new int[] {4, 2, 2, 3}, false));
    assertFalse(CompositionStatisticFilter.unimodal(new int[] {4, 2, 2, 3}, true));
    assertTrue(CompositionStatisticFilter.isAlternating(new int[] {2, 2, 3, 2}, false));
    assertFalse(CompositionStatisticFilter.isAlternating(new int[] {2, 2, 3, 2}, true));
  }

  public void testIntervalAndGrowth() {
    assertTrue(CompositionStatisticFilter.coversInterval(new int[0], true));
    assertTrue(CompositionStatisticFilter.coversInterval(new int[] {3, 3, 2}, false));
    assertFalse(CompositionStatisticFilter.coversInterval(new int[] {3, 3, 2}, true));
    assertFalse(CompositionStatisticFilter.coversInterval(new int[] {1, 3, 3}, false));
    assertTrue(CompositionStatisticFilter.isPermutation(new int[] {3, 1, 2}));
    assertFalse(CompositionStatisticFilter.isPermutation(new int[] {3, 1, 3}));
    assertTrue(CompositionStatisticFilter.restrictedGrowth(new int[] {1, 2, 1, 3}));
    assertFalse(CompositionStatisticFilter.restrictedGrowth(new int[] {1, 3, 2}));
    assertFalse(CompositionStatisticFilter.restrictedGrowth(new int[0]));
  }

  public void testArithmeticAndRuns() {
    assertTrue(CompositionStatisticFilter.twins(new int[] {1, 1, 2, 2, 1, 1}, false, true));
    assertFalse(CompositionStatisticFilter.twins(new int[] {1, 1, 2, 2, 1, 1}, true, false));
    assertFalse(CompositionStatisticFilter.twins(new int[] {1, 1, 1, 1}, false, true));
    assertTrue(CompositionStatisticFilter.pairwiseCoprime(new int[] {6, 5, 7}, true));
    assertFalse(CompositionStatisticFilter.pairwiseCoprime(new int[] {6, 10, 15}, true));
    assertFalse(CompositionStatisticFilter.pairwiseCoprime(new int[] {6}, false));
    assertTrue(CompositionStatisticFilter.integralGeometricMean(new int[] {2, 8}));
    assertFalse(CompositionStatisticFilter.integralGeometricMean(new int[] {2, 3}));
    assertTrue(CompositionStatisticFilter.equalProductAndSum(new int[] {1, 2, 3}));
  }
}
