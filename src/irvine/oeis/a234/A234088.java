package irvine.oeis.a234;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234088 Number of (n+1)X(5+1) 0..5 arrays with every 2X2 subblock having the sum of the absolute values of all six edge and diagonal differences equal to 10.
 * @author Gregory Morse
 */
public class A234088 extends ArraySelector {

  /** Construct the sequence. */
  public A234088() {
    super(1, new BlockConstraintArray(1, 1, 1, 6, Rule.ALL_ABS, false, 10), 1, n -> new int[] {n + 1, 6});
  }
}
