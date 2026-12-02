package irvine.oeis.a233;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A233914 Number of (n+1) X (5+1) 0..7 arrays with every 2 X 2 subblock having the sum of the squares of the edge differences equal to 30, and no two adjacent values equal.
 * @author Gregory Morse
 */
public class A233914 extends ArraySelector {

  /** Construct the sequence. */
  public A233914() {
    super(1, new BlockConstraintArray(1, 1, 1, 8, Rule.EDGE_SQUARE, true, 30), 1, n -> new int[] {n + 1, 6});
  }
}
