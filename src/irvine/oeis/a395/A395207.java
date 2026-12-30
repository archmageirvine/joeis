package irvine.oeis.a395;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.RationalLambdaSequence;

/**
 * A395207 Numerator of the probability that the unique circle passing through three points, selected independently and uniformly at random in an n-ball, is entirely contained within that n-ball, divided by Pi^2 if n is odd.
 * @author Gregory Morse
 */
public class A395207 extends RationalLambdaSequence {

  // Gamma(m/2)/Gamma((m+1)/2) with the power of sqrt(Pi) removed.
  static Q ratio(final long m) {
    final long k = m / 2;
    final Q q = new Q(Binomial.binomial(2 * k, k), Z.ONE.shiftLeft(2 * k));
    return (m & 1) == 1 ? q : q.multiply(k).reciprocal();
  }

  static Q circle(final long n) {
    return ratio(n).pow(3).multiply(ratio(3 * n - 1)).multiply(n - 1).multiply(n).multiply(n).divide(6 * (2 * n + 1));
  }

  /** Construct the sequence. */
  public A395207() {
    super(2, A395207::circle);
  }
}
