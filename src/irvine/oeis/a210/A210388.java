package irvine.oeis.a210;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A210388 Number of (n+1)X7 0..2 arrays with every 2X2 subblock having one, two or three distinct clockwise edge differences.
 * @author Gregory Morse
 */
public class A210388 extends ArraySelector {

  /** Construct the sequence. */
  public A210388() {
    super(1, new BlockConstraintArray(1, 1, 1, 3, Rule.DISTINCT_EDGE_DIFFERENCES, false, 1, 2, 3), 1, n -> new int[] {n + 1, 7});
  }
}
