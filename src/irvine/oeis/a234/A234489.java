package irvine.oeis.a234;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234489 Number of (n+1) X (7+1) 0..3 arrays with every 2 X 2 subblock having its diagonal sum differing from its antidiagonal sum by 2 (constant-stress 1 X 1 tilings).
 * @author Gregory Morse
 */
public class A234489 extends ArraySelector {

  /** Construct the sequence. */
  public A234489() {
    super(1, new BlockConstraintArray(1, 1, 1, 4, Rule.STRESS, false, 2), 1, n -> new int[] {n + 1, 8});
  }
}
