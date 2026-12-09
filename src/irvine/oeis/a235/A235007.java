package irvine.oeis.a235;

import irvine.oeis.ConstantStressRowTransfer;
import irvine.oeis.triangle.LambdaArray;

/**
 * A235007 T(n,k) the number of (n+1) X (k+1) 0..7 arrays with every 2 X 2 subblock having its diagonal sum differing from its antidiagonal sum by 2, with no adjacent elements equal (constant-stress tilted 1 X 1 tilings).
 * differing from its antidiagonal sum by 2, with no adjacent elements equal (constant-stress tilted 1 X 1 tilings).
 * @author Gregory Morse
 */
public class A235007 extends LambdaArray {

  /** Construct the sequence. */
  public A235007() {
    this(new ConstantStressRowTransfer(7, 2, true));
  }

  private A235007(final ConstantStressRowTransfer rule) {
    super(1, 1, 1, -1, (n, k) -> rule.count(n + 1, k + 1));
  }
}
