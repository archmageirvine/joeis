package irvine.oeis.a234;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234554 Number of (n+1) X (5+1) 0..6 arrays with every 2 X 2 subblock having its diagonal sum differing from its antidiagonal sum by 3 (constant-stress 1 X 1 tilings).
 * @author Gregory Morse
 */
public class A234554 extends ArraySelector {

  /** Construct the sequence. */
  public A234554() {
    super(1, new BlockConstraintArray(1, 1, 1, 7, Rule.STRESS, false, 3), 1, n -> new int[] {n + 1, 6});
  }
}
