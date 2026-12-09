package irvine.oeis.a234;

import irvine.oeis.ConstantStressRowTransfer;
import irvine.oeis.LambdaSequence;

/**
 * A234896 Number of (n+1) X (6+1) 0..6 arrays with every 2 X 2 subblock having its diagonal sum differing from its antidiagonal sum by 1, with no adjacent elements equal (constant-stress tilted 1 X 1 tilings).
 * antidiagonal sum by 1, with no adjacent elements equal (constant-stress tilted 1 X 1 tilings).
 * @author Gregory Morse
 */
public class A234896 extends LambdaSequence {

  /** Construct the sequence. */
  public A234896() {
    this(new ConstantStressRowTransfer(6, 1, true));
  }

  private A234896(final ConstantStressRowTransfer rule) {
    super(1, n -> rule.count(Math.toIntExact(n + 1), 7));
  }
}
