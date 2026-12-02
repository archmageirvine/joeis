package irvine.oeis.a233;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A233729 Number of (n+1)X(4+1) 0..3 arrays with every 2X2 subblock having the sum of the absolute values of the edge differences equal to 6 and no adjacent elements equal.
 * @author Gregory Morse
 */
public class A233729 extends ArraySelector {

  /** Construct the sequence. */
  public A233729() {
    super(1, new BlockConstraintArray(1, 1, 1, 4, Rule.EDGE_ABS, true, 6), 1, n -> new int[] {n + 1, 5});
  }
}
