package irvine.oeis.a234;

import irvine.oeis.ConstantStressArray;
import irvine.oeis.triangle.LambdaArray;

/**
 * A234690 T(n,k) is the number of (n+1) X (k+1) 0..6 arrays with every 2 X 2 subblock having its diagonal sum differing from its antidiagonal sum by 5 (constant-stress 1 X 1 tilings).
 * differing from its antidiagonal sum by 5 (constant-stress 1 X 1 tilings).
 * @author Gregory Morse
 */
public class A234690 extends LambdaArray {

  /** Construct the sequence. */
  public A234690() {
    this(new ConstantStressArray(6, 5, false));
  }

  private A234690(final ConstantStressArray rule) {
    super(1, 1, 1, -1, (n, k) -> rule.count(n + 1, k + 1));
  }
}
