package irvine.oeis.a234;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234207 Number of (n+1)X(7+1) 0..5 arrays with every 2X2 subblock having the sum of the absolute values of all six edge and diagonal differences equal to 15.
 * @author Gregory Morse
 */
public class A234207 extends ArraySelector {

  /** Construct the sequence. */
  public A234207() {
    super(1, new BlockConstraintArray(1, 1, 1, 6, Rule.ALL_ABS, false, 15), 1, n -> new int[] {n + 1, 8});
  }
}
