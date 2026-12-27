package irvine.oeis.a340;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutivePrimeExpression;

/**
 * A340463 Primes p such that p*q+r*s+t*u is prime, where p,q,r,s,t,u are consecutive primes.
 * @author Gregory Morse
 */
public class A340463 extends ConsecutivePrimeExpression {

  protected A340463(final boolean first) {
    super(1, first, 1);
  }

  /** Construct the sequence. */
  public A340463() {
    this(true);
  }

  @Override
  protected Z numerator() {
    final Z p = prime(0);
    final Z q = prime(1);
    final Z r = prime(2);
    final Z s = prime(3);
    final Z t = prime(4);
    final Z u = prime(5);
    return p.multiply(q).add(r.multiply(s)).add(t.multiply(u));
  }
}
