package irvine.oeis.a233;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A233664 Number of (n+1)X(6+1) 0..6 arrays with every 2X2 subblock having the sum of the squares of the edge differences equal to 26.
 * @author Gregory Morse
 */
public class A233664 extends ArraySelector {

  /** Construct the sequence. */
  public A233664() {
    super(1, new BlockConstraintArray(1, 1, 1, 7, Rule.EDGE_SQUARE, false, 26), 1, n -> new int[] {n + 1, 7});
  }
}
