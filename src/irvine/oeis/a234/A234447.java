package irvine.oeis.a234;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234447 Number of (n+1) X (4+1) 0..4 arrays with every 2 X 2 subblock having its diagonal sum differing from its antidiagonal sum by 1 (constant-stress 1 X 1 tilings).
 * @author Gregory Morse
 */
public class A234447 extends ArraySelector {

  /** Construct the sequence. */
  public A234447() {
    super(1, new BlockConstraintArray(1, 1, 1, 5, Rule.STRESS, false, 1), 1, n -> new int[] {n + 1, 5});
  }
}
