package irvine.oeis.a234;

import irvine.oeis.ConstantStressArray;
import irvine.oeis.LambdaSequence;

/**
 * A234711 Number of (n+1) X (7+1) 0..7 arrays with every 2 X 2 subblock having its diagonal sum differing from its antidiagonal sum by 6 (constant-stress 1 X 1 tilings).
 * antidiagonal sum by 6 (constant-stress 1 X 1 tilings).
 * @author Gregory Morse
 */
public class A234711 extends LambdaSequence {

  /** Construct the sequence. */
  public A234711() {
    this(new ConstantStressArray(7, 6, false));
  }

  private A234711(final ConstantStressArray rule) {
    super(1, n -> rule.count(Math.toIntExact(n + 1), 8));
  }
}
