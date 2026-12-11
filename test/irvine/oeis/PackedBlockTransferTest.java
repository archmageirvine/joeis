package irvine.oeis;

import irvine.oeis.BlockConstraintArray.Rule;

import junit.framework.TestCase;

public class PackedBlockTransferTest extends TestCase {

  public void testTransfersAgree() {
    for (final Rule rule : new Rule[] {Rule.NONSINGULAR, Rule.RANGE_LE, Rule.EDGE_ABS, Rule.DISTINCT_EDGE_DIFFERENCES}) {
      for (final boolean unequal : new boolean[] {false, true}) {
        final BlockConstraintArray strips = new BlockConstraintArray(1, 2, 2, 3, rule, unequal, 2);
        final BlockConstraintArray packed = new BlockConstraintArray(1, 2, 2, 3, rule, unequal, true, 2);
        for (int h = 2; h <= 5; ++h) {
          for (int w = 2; w <= 5; ++w) {
            assertEquals(strips.matrixElement(h, w), packed.matrixElement(h, w));
          }
        }
      }
    }
  }
}
