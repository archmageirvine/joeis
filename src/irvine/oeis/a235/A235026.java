package irvine.oeis.a235;

import irvine.oeis.ConstantStressArray;
import irvine.oeis.triangle.LambdaArray;

/**
 * A235026 T(n,k) is the number of (n+1) X (k+1) 0..5 arrays with every 2 X 2 subblock having its diagonal sum differing from its antidiagonal sum by 3, with no adjacent elements equal (constant-stress tilted 1 X 1 tilings).
 * differing from its antidiagonal sum by 3, with no adjacent elements equal (constant-stress tilted 1 X 1 tilings).
 * @author Gregory Morse
 */
public class A235026 extends LambdaArray {

  /** Construct the sequence. */
  public A235026() {
    this(new ConstantStressArray(5, 3, true));
  }

  private A235026(final ConstantStressArray rule) {
    super(1, 1, 1, -1, (n, k) -> rule.count(n + 1, k + 1));
  }
}
