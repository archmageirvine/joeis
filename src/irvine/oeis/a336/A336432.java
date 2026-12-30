package irvine.oeis.a336;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A336432 Number of ordered quadruples of divisors (d_i, d_j, d_k, d_m) of n such that GCD(d_i, d_j, d_k, d_m) &gt; 1.
 * @author Gregory Morse
 */
public class A336432 extends LambdaSequence {

  /** Construct the sequence. */
  public A336432() {
    super(1, n -> count(n, 4));
  }

  // Count increasing tuples by inclusion-exclusion on common prime factors.
  static Z count(final long n, final int size) {
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (!d.equals(Z.ONE)) {
        sum = sum.subtract(Binomial.binomial(Functions.SIGMA0.l(n / d.longValue()), size).multiply(Functions.MOBIUS.i(d)));
      }
    }
    return sum;
  }
}
