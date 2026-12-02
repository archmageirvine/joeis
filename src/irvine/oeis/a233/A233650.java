package irvine.oeis.a233;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A233650 Number of (n+1)X(5+1) 0..5 arrays with every 2X2 subblock having the sum of the squares of the edge differences equal to 14.
 * @author Gregory Morse
 */
public class A233650 extends ArraySelector {

  /** Construct the sequence. */
  public A233650() {
    super(1, new BlockConstraintArray(1, 1, 1, 6, Rule.EDGE_SQUARE, false, 14), 1, n -> new int[] {n + 1, 6});
  }
}
