package irvine.oeis.a233;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A233719 Number of (n+1) X (2+1) 0..7 arrays with every 2 X 2 subblock having the sum of the squares of the edge differences equal to 26.
 * @author Gregory Morse
 */
public class A233719 extends ArraySelector {

  /** Construct the sequence. */
  public A233719() {
    super(1, new BlockConstraintArray(1, 1, 1, 8, Rule.EDGE_SQUARE, false, 26), 1, n -> new int[] {n + 1, 3});
  }
}
