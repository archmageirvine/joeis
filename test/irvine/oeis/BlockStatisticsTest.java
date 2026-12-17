package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.BlockConstraintArray.Rule;

import junit.framework.TestCase;

/**
 * Tests the corresponding block statistics.
 * @author Gregory Morse
 */
public class BlockStatisticsTest extends TestCase {

  public void testMedians() {
    final BlockConstraintArray equal = new BlockConstraintArray(1, 2, 2, 4, Rule.EQUAL_MEDIANS, false, true, 1);
    final BlockConstraintArray distinct = new BlockConstraintArray(1, 2, 2, 4, Rule.EQUAL_MEDIANS, false, true, 0);
    assertEquals(Z.valueOf(256), equal.next().add(distinct.next()));
    assertEquals(Z.valueOf(688), equal.next());
  }

  public void testRules() {
    assertEquals(Z.valueOf(56), new BlockConstraintArray(1, 2, 2, 4, Rule.BOUNDED_RISE_DIRECTIONS, false, 1).next());
    assertEquals(Z.valueOf(110), new BlockConstraintArray(1, 2, 2, 4, Rule.BOUNDED_RISE_DIRECTIONS, false, 1, 2).next());
    assertEquals(Z.valueOf(107), new BlockConstraintArray(1, 2, 2, 4, Rule.PAIR_SUM_MOD, false, 4).matrixElement(3, 2));
    assertEquals(Z.valueOf(31), new BlockConstraintArray(1, 2, 2, 3, Rule.PAIR_SUM_MOD, false, 3).next());
    assertEquals(Z.valueOf(33), new BlockConstraintArray(1, 2, 2, 3, Rule.BALANCED_EXTREMES, false).next());
    assertEquals(Z.valueOf(9), new BlockConstraintArray(1, 2, 2, 2, Rule.SINGLE_OR_PAIR, false, 1).next());
  }
}
