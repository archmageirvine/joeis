package irvine.oeis.a234;

import irvine.oeis.ConstantStressRowTransfer;
import irvine.oeis.LambdaSequence;

/**
 * A234920 Number of (n+1) X (7+1) 0..4 arrays with every 2 X 2 subblock having its diagonal sum differing from its antidiagonal sum by 2, with no adjacent elements equal (constant-stress tilted 1 X 1 tilings).
 * antidiagonal sum by 2, with no adjacent elements equal (constant-stress tilted 1 X 1 tilings).
 * @author Gregory Morse
 */
public class A234920 extends LambdaSequence {

  /** Construct the sequence. */
  public A234920() {
    this(new ConstantStressRowTransfer(4, 2, true));
  }

  private A234920(final ConstantStressRowTransfer rule) {
    super(1, n -> rule.count(Math.toIntExact(n + 1), 8));
  }
}
