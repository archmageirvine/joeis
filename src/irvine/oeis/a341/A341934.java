package irvine.oeis.a341;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutivePrimeExpression;

/**
 * A341934 Primes p such that 2*p*q-2*q*r+r*s is prime, where p,q,r,s are consecutive primes.
 * @author Gregory Morse
 */
public class A341934 extends ConsecutivePrimeExpression {

  protected A341934(final boolean first) {
    super(1, first, 1);
  }

  /** Construct the sequence. */
  public A341934() {
    this(true);
  }

  @Override
  protected Z numerator() {
    final Z p = prime(0);
    final Z q = prime(1);
    final Z r = prime(2);
    final Z s = prime(3);
    return p.subtract(r).multiply(q).multiply2().add(r.multiply(s));
  }
}
