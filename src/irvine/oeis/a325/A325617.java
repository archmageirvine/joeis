package irvine.oeis.a325;

import irvine.factor.prime.Fast;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a115.A115627;

/**
 * A325617 Multinomial coefficient of the prime signature of n!.
 * @author Gregory Morse
 */
public class A325617 extends LambdaSequence {

  private static final Fast PRIME = new Fast();

  private static Z arrangements(final long n) {
    Z prod = Z.ONE;
    long total = 0;
    for (long p = 2; p <= n; p = PRIME.nextPrime(p)) {
      final long e = A115627.valuation(n, p);
      total += e;
      prod = prod.multiply(Binomial.binomial(total, e));
    }
    return prod;
  }

  /** Construct the sequence. */
  public A325617() {
    super(0, A325617::arrangements);
  }
}
