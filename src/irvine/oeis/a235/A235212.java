package irvine.oeis.a235;

import irvine.oeis.ConstantStressArray;
import irvine.oeis.triangle.LambdaArray;

/**
 * A235212 T(n,k) is the number of (n+1) X (k+1) 0..7 arrays with every 2 X 2 subblock having its diagonal sum differing from its antidiagonal sum by 5, with no adjacent elements equal (constant-stress tilted 1 X 1 tilings).
 * differing from its antidiagonal sum by 5, with no adjacent elements equal (constant-stress tilted 1 X 1 tilings).
 * @author Gregory Morse
 */
public class A235212 extends LambdaArray {

  /** Construct the sequence. */
  public A235212() {
    this(new ConstantStressArray(7, 5, true));
  }

  private A235212(final ConstantStressArray rule) {
    super(1, 1, 1, -1, (n, k) -> rule.count(n + 1, k + 1));
  }
}
