package irvine.oeis.a233;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A233950 Number of (n+1)X(n+1) 0..5 arrays with every 2X2 subblock having the sum of the squares of the edge differences equal to 10, and no two adjacent values equal.
 * @author Gregory Morse
 */
public class A233950 extends ArraySelector {

  /** Construct the sequence. */
  public A233950() {
    super(1, new BlockConstraintArray(1, 1, 1, 6, Rule.EDGE_SQUARE, true, 10), 1, n -> new int[] {n + 1, n + 1});
  }
}
