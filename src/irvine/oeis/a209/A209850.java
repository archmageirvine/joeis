package irvine.oeis.a209;

import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.array.QuarterBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A209850 1/4 the number of (n+1)X(n+1) 0..3 arrays with every 2X2 subblock having one or four distinct clockwise edge differences.
 * @author Gregory Morse
 */
public class A209850 extends ArraySelector {

  /** Construct the sequence. */
  public A209850() {
    super(1, new QuarterBlockArray(4, Rule.DISTINCT_EDGE_DIFFERENCES, 1, 4), 1, n -> new int[] {n + 1, n + 1});
  }
}
