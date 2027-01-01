package irvine.oeis.a240;

import irvine.math.z.InverseSigma;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A240667 a(n) is the GCD of the solutions x of sigma(x) = n; sigma(n) = A000203(n) = sum of divisors of n.
 * @author Gregory Morse
 */
public class A240667 extends LambdaSequence {

  /** Construct the sequence. */
  public A240667() {
    super(1, n -> {
      Z g = Z.ZERO;
      for (final Z x : InverseSigma.inverseSigma(Z.valueOf(n), 1)) {
        g = g.gcd(x);
      }
      return g;
    });
  }
}
