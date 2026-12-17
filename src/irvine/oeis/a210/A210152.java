package irvine.oeis.a210;

import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.array.QuarterBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A210152 1/4 the number of (n+1)X5 0..3 arrays with every 2X2 subblock having one, three or four distinct clockwise edge differences.
 * @author Gregory Morse
 */
public class A210152 extends ArraySelector {

  /** Construct the sequence. */
  public A210152() {
    super(1, new QuarterBlockArray(4, Rule.DISTINCT_EDGE_DIFFERENCES, 1, 3, 4), 1, n -> new int[] {n + 1, 5});
  }
}
