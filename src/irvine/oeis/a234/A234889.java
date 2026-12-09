package irvine.oeis.a234;

import irvine.oeis.ConstantStressRowTransfer;
import irvine.oeis.LambdaSequence;

/**
 * A234889 Number of (n+1) X (7+1) 0..5 arrays with every 2 X 2 subblock having its diagonal sum differing from its antidiagonal sum by 1, with no adjacent elements equal (constant-stress tilted 1 X 1 tilings).
 * antidiagonal sum by 1, with no adjacent elements equal (constant-stress tilted 1 X 1 tilings).
 * @author Gregory Morse
 */
public class A234889 extends LambdaSequence {

  /** Construct the sequence. */
  public A234889() {
    this(new ConstantStressRowTransfer(5, 1, true));
  }

  private A234889(final ConstantStressRowTransfer rule) {
    super(1, n -> rule.count(Math.toIntExact(n + 1), 8));
  }
}
