package irvine.oeis.a234;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234110 Number of (n+1)X(4+1) 0..4 arrays with every 2X2 subblock having the sum of the absolute values of all six edge and diagonal differences equal to 12.
 * @author Gregory Morse
 */
public class A234110 extends ArraySelector {

  /** Construct the sequence. */
  public A234110() {
    super(1, new BlockConstraintArray(1, 1, 1, 5, Rule.ALL_ABS, false, 12), 1, n -> new int[] {n + 1, 5});
  }
}
