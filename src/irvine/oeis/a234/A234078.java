package irvine.oeis.a234;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234078 Number of (n+1)X(3+1) 0..4 arrays with every 2X2 subblock having the sum of the absolute values of all six edge and diagonal differences equal to 10.
 * @author Gregory Morse
 */
public class A234078 extends ArraySelector {

  /** Construct the sequence. */
  public A234078() {
    super(1, new BlockConstraintArray(1, 1, 1, 5, Rule.ALL_ABS, false, 10), 1, n -> new int[] {n + 1, 4});
  }
}
