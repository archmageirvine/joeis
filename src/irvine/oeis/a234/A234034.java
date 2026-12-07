package irvine.oeis.a234;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234034 Number of (n+1) X (6+1) 0..4 arrays with every 2 X 2 subblock having the absolute values of all six edge and diagonal differences no larger than 1.
 * @author Gregory Morse
 */
public class A234034 extends ArraySelector {

  /** Construct the sequence. */
  public A234034() {
    super(1, new BlockConstraintArray(1, 1, 1, 5, Rule.RANGE_LE, false, 1), 1, n -> new int[] {n + 1, 7});
  }
}
