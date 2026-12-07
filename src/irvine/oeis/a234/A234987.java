package irvine.oeis.a234;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234987 Number of (n+1) X (4+1) 0..5 arrays with every 2 X 2 subblock having its diagonal sum differing from its antidiagonal sum by 2, with no adjacent elements equal (constant-stress tilted 1 X 1 tilings).
 * @author Gregory Morse
 */
public class A234987 extends ArraySelector {

  /** Construct the sequence. */
  public A234987() {
    super(1, new BlockConstraintArray(1, 1, 1, 6, Rule.STRESS, true, 2), 1, n -> new int[] {n + 1, 5});
  }
}
