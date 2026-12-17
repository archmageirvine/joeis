package irvine.oeis.a209;

import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.array.QuarterBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A209714 1/4 the number of (n+1)X7 0..3 arrays with every 2X2 subblock having distinct clockwise edge differences.
 * @author Gregory Morse
 */
public class A209714 extends ArraySelector {

  /** Construct the sequence. */
  public A209714() {
    super(1, new QuarterBlockArray(4, Rule.DISTINCT_EDGE_DIFFERENCES, 4), 1, n -> new int[] {n + 1, 7});
  }
}
