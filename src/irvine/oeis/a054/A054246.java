package irvine.oeis.a054;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a065.A065091;

/**
 * A054246 Non-Cayley-isomorphic circulant p^2-tournaments, indexed by odd primes p.
 * @author Gregory Morse
 */
public class A054246 extends AbstractSequence {

  private final A065091 mPrimes = new A065091();

  /** Construct the sequence. */
  public A054246() {
    super(3);
  }

  @Override
  public Z next() {
    final int p = mPrimes.next().intValueExact();
    Z sum = Z.ZERO;
    for (final Z rr : Jaguar.factor(p - 1).divisors()) {
      if (rr.isOdd()) {
        final int r = rr.intValue();
        sum = sum.add(Functions.PHI.z(r).shiftLeft((p - 1) / r / 2));
      }
    }
    return sum.divide(p - 1).square();
  }
}
