package irvine.oeis.a233;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A233791 Number of (n+1) X (7+1) 0..3 arrays with every 2 X 2 subblock having the sum of the squares of all six edge and diagonal differences equal to 11.
 * @author Gregory Morse
 */
public class A233791 extends ArraySelector {

  /** Construct the sequence. */
  public A233791() {
    super(1, new BlockConstraintArray(1, 1, 1, 4, Rule.ALL_SQUARE, false, 11), 1, n -> new int[] {n + 1, 8});
  }
}
