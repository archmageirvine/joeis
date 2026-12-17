package irvine.oeis.a210;

import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.array.QuarterBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A210354 1/4 the number of (n+1) X 8 0..3 arrays with every 2 X 2 subblock having one, two or three distinct clockwise edge differences.
 * @author Gregory Morse
 */
public class A210354 extends ArraySelector {

  /** Construct the sequence. */
  public A210354() {
    super(1, new QuarterBlockArray(4, Rule.DISTINCT_EDGE_DIFFERENCES, 1, 2, 3), 1, n -> new int[] {n + 1, 8});
  }
}
