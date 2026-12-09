package irvine.oeis.a234;

import irvine.oeis.ConstantStressArray;
import irvine.oeis.LambdaSequence;

/**
 * A234657 Number of (n+1) X (7+1) 0..5 arrays with every 2 X 2 subblock having its diagonal sum differing from its antidiagonal sum by 4 (constant-stress 1 X 1 tilings).
 * antidiagonal sum by 4 (constant-stress 1 X 1 tilings).
 * @author Gregory Morse
 */
public class A234657 extends LambdaSequence {

  /** Construct the sequence. */
  public A234657() {
    this(new ConstantStressArray(5, 4, false));
  }

  private A234657(final ConstantStressArray rule) {
    super(1, n -> rule.count(Math.toIntExact(n + 1), 8));
  }
}
