package irvine.oeis.a234;

import irvine.oeis.ConstantStressRowTransfer;
import irvine.oeis.triangle.LambdaArray;

/**
 * A234898 T(n,k) is the number of (n+1) X (k+1) 0..6 arrays with every 2 X 2 subblock having its diagonal sum differing from its antidiagonal sum by 1, with no adjacent elements equal (constant-stress tilted 1 X 1 tilings).
 * differing from its antidiagonal sum by 1, with no adjacent elements equal (constant-stress tilted 1 X 1 tilings).
 * @author Gregory Morse
 */
public class A234898 extends LambdaArray {

  /** Construct the sequence. */
  public A234898() {
    this(new ConstantStressRowTransfer(6, 1, true));
  }

  private A234898(final ConstantStressRowTransfer rule) {
    super(1, 1, 1, -1, (n, k) -> rule.count(n + 1, k + 1));
  }
}
