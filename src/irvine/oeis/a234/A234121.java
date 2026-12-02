package irvine.oeis.a234;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234121 Number of (n+1)X(7+1) 0..2 arrays with every 2X2 subblock having the absolute values of all six edge and diagonal differences no larger than 1.
 * @author Gregory Morse
 */
public class A234121 extends ArraySelector {

  /** Construct the sequence. */
  public A234121() {
    super(1, new BlockConstraintArray(1, 1, 1, 3, Rule.RANGE_LE, false, 1), 1, n -> new int[] {n + 1, 8});
  }
}
