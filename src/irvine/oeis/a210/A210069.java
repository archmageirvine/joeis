package irvine.oeis.a210;

import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.array.QuarterBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A210069 1/4 the number of (n+1)X(n+1) 0..3 arrays with every 2X2 subblock having one or three distinct clockwise edge differences.
 * @author Gregory Morse
 */
public class A210069 extends ArraySelector {

  /** Construct the sequence. */
  public A210069() {
    super(1, new QuarterBlockArray(4, Rule.DISTINCT_EDGE_DIFFERENCES, 1, 3), 1, n -> new int[] {n + 1, n + 1});
  }
}
