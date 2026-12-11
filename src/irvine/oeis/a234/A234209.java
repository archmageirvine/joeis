package irvine.oeis.a234;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234209 Number of (n+1)X(n+1) 0..4 arrays with every 2X2 subblock having the sum of the squares of all six edge and diagonal differences equal to 11.
 * @author Gregory Morse
 */
public class A234209 extends ArraySelector {

  /** Construct the sequence. */
  public A234209() {
    super(1, new BlockConstraintArray(1, 1, 1, 5, Rule.ALL_SQUARE, false, 11), 1, n -> new int[] {n + 1, n + 1});
  }
}
