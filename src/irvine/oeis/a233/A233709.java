package irvine.oeis.a233;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A233709 Number of (n+1)X(n+1) 0..4 arrays with every 2X2 subblock having the sum of the squares of the edge differences equal to 14.
 * @author Gregory Morse
 */
public class A233709 extends ArraySelector {

  /** Construct the sequence. */
  public A233709() {
    super(1, new BlockConstraintArray(1, 1, 1, 5, Rule.EDGE_SQUARE, false, 14), 1, n -> new int[] {n + 1, n + 1});
  }
}
