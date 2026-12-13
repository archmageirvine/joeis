package irvine.oeis.a370;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.PhiSigmaFunctions;

/**
 * A370689 Numerator of sigma(phi(n))/phi(sigma(n)), where sigma is the sum of the divisors function and phi is the Euler totient function.
 * @author Gregory Morse
 */
public class A370689 extends LambdaSequence {

  static Q ratio(final long n) {
    final Z k = Z.valueOf(n);
    return new Q(PhiSigmaFunctions.sigmaPhi(k), PhiSigmaFunctions.phiSigma(k));
  }

  /** Construct the sequence. */
  public A370689() {
    super(1, n -> ratio(n).num());
  }
}
