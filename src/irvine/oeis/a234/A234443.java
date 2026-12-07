package irvine.oeis.a234;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

/**
 * A234443 T(n,k) is the number of (n+1) X (k+1) 0..2 arrays with every 2 X 2 subblock having its diagonal sum differing from its antidiagonal sum by 1 (constant-stress 1 X 1 tilings).
 * @author Gregory Morse
 */
public class A234443 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A234443() {
    super(1, 2, 2, 3, Rule.STRESS, false, 1);
  }
}
