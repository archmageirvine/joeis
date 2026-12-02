package irvine.oeis.a233;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A233713 Number of (n+1) X (4+1) 0..4 arrays with every 2 X 2 subblock having the sum of the squares of the edge differences equal to 14.
 * @author Gregory Morse
 */
public class A233713 extends ArraySelector {

  /** Construct the sequence. */
  public A233713() {
    super(1, new BlockConstraintArray(1, 1, 1, 5, Rule.EDGE_SQUARE, false, 14), 1, n -> new int[] {n + 1, 5});
  }
}
