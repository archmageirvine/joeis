package irvine.oeis.a233;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A233641 Number of (n+1) X (5+1) 0..2 arrays with every 2 X 2 subblock having the sum of the squares of the edge differences equal to 2.
 * @author Gregory Morse
 */
public class A233641 extends ArraySelector {

  /** Construct the sequence. */
  public A233641() {
    super(1, new BlockConstraintArray(1, 1, 1, 3, Rule.EDGE_SQUARE, false, 2), 1, n -> new int[] {n + 1, 6});
  }
}
