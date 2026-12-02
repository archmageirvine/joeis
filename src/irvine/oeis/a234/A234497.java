package irvine.oeis.a234;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

/**
 * A234497 T(n,k) is the number of (n+1) X (k+1) 0..5 arrays with every 2 X 2 subblock having its diagonal sum differing from its antidiagonal sum by 2 (constant-stress 1 X 1 tilings).
 * @author Gregory Morse
 */
public class A234497 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A234497() {
    super(1, 2, 2, 6, Rule.STRESS, false, 2);
  }
}
