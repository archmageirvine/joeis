package irvine.oeis.a233;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A233856 Number of (n+1)X(4+1) 0..7 arrays with every 2X2 subblock having the sum of the squares of all six edge and diagonal differences equal to 59.
 * @author Gregory Morse
 */
public class A233856 extends ArraySelector {

  /** Construct the sequence. */
  public A233856() {
    super(1, new BlockConstraintArray(1, 1, 1, 8, Rule.ALL_SQUARE, false, 59), 1, n -> new int[] {n + 1, 5});
  }
}
