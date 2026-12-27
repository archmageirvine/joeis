package irvine.oeis.a348;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutivePrimeExpression;

/**
 * A348313 Primes q such that q^3+r^5+s^7 is also prime, where q,r,s are consecutive primes.
 * @author Gregory Morse
 */
public class A348313 extends ConsecutivePrimeExpression {

  protected A348313(final boolean first) {
    super(1, first, 1);
  }

  /** Construct the sequence. */
  public A348313() {
    this(true);
  }

  @Override
  protected Z numerator() {
    final Z p = prime(0);
    final Z q = prime(1);
    final Z r = prime(2);
    return p.pow(3).add(q.pow(5)).add(r.pow(7));
  }
}
