package irvine.oeis.a235;

import irvine.oeis.FixedTwoByTwoSum;
import irvine.oeis.triangle.LambdaArray;

/**
 * A235280 T(n,k) is the number of (n+1) X (k+1) 0..4 arrays with every 2 X 2 subblock having its diagonal sum differing from its antidiagonal sum by 5 (constant-stress 1 X 1 tilings).
 * differing from its antidiagonal sum by 5 (constant-stress 1 X 1 tilings).
 * @author Gregory Morse
 */
public class A235280 extends LambdaArray {

  /** Construct the sequence. */
  public A235280() {
    super(1, 1, 1, -1, (n, k) -> FixedTwoByTwoSum.highStress(n + 1, k + 1, 4, 5));
  }
}
