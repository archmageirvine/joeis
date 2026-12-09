package irvine.oeis.a234;

import irvine.oeis.ConstantStressArray;
import irvine.oeis.LambdaSequence;

/**
 * A234726 Number of (n+1) X (6+1) 0..7 arrays with every 2 X 2 subblock having its diagonal sum differing from its antidiagonal sum by 7 (constant-stress 1 X 1 tilings).
 * antidiagonal sum by 7 (constant-stress 1 X 1 tilings).
 * @author Gregory Morse
 */
public class A234726 extends LambdaSequence {

  /** Construct the sequence. */
  public A234726() {
    this(new ConstantStressArray(7, 7, false));
  }

  private A234726(final ConstantStressArray rule) {
    super(1, n -> rule.count(Math.toIntExact(n + 1), 7));
  }
}
