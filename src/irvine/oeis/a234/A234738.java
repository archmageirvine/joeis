package irvine.oeis.a234;

import irvine.oeis.FixedTwoByTwoSum;
import irvine.oeis.triangle.LambdaArray;

/**
 * A234738 T(n,k) is the number of (n+1) X (k+1) 0..7 arrays with every 2 X 2 subblock having its diagonal sum differing from its antidiagonal sum by 8 (constant-stress 1 X 1 tilings).
 * differing from its antidiagonal sum by 8 (constant-stress 1 X 1 tilings).
 * @author Gregory Morse
 */
public class A234738 extends LambdaArray {

  /** Construct the sequence. */
  public A234738() {
    super(1, 1, 1, -1, (n, k) -> FixedTwoByTwoSum.highStress(n + 1, k + 1, 7, 8));
  }
}
