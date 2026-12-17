package irvine.oeis.a210;

import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.array.QuarterBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A210347 1/4 the number of (n+1)X(n+1) 0..3 arrays with every 2X2 subblock having one, two or three distinct clockwise edge differences.
 * @author Gregory Morse
 */
public class A210347 extends ArraySelector {

  /** Construct the sequence. */
  public A210347() {
    super(1, new QuarterBlockArray(4, Rule.DISTINCT_EDGE_DIFFERENCES, 1, 2, 3), 1, n -> new int[] {n + 1, n + 1});
  }
}
