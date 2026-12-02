package irvine.oeis.a234;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234709 Number of (n+1) X (5+1) 0..7 arrays with every 2 X 2 subblock having its diagonal sum differing from its antidiagonal sum by 6 (constant-stress 1 X 1 tilings).
 * @author Gregory Morse
 */
public class A234709 extends ArraySelector {

  /** Construct the sequence. */
  public A234709() {
    super(1, new BlockConstraintArray(1, 1, 1, 8, Rule.STRESS, false, 6), 1, n -> new int[] {n + 1, 6});
  }
}
