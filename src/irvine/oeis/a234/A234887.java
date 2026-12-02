package irvine.oeis.a234;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234887 Number of (n+1) X (5+1) 0..5 arrays with every 2 X 2 subblock having its diagonal sum differing from its antidiagonal sum by 1, with no adjacent elements equal (constant-stress tilted 1 X 1 tilings).
 * @author Gregory Morse
 */
public class A234887 extends ArraySelector {

  /** Construct the sequence. */
  public A234887() {
    super(1, new BlockConstraintArray(1, 1, 1, 6, Rule.STRESS, true, 1), 1, n -> new int[] {n + 1, 6});
  }
}
