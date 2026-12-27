package irvine.oeis.a342;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutivePrimeExpression;

/**
 * A342508 Primes p such that (q*r-p*s)/2 is prime, where p,q,r,s are consecutive primes.
 * @author Gregory Morse
 */
public class A342508 extends ConsecutivePrimeExpression {

  /** Construct the sequence. */
  public A342508() {
    super(1, true, 2);
  }

  @Override
  protected Z numerator() {
    final Z p = prime(0);
    final Z q = prime(1);
    final Z r = prime(2);
    final Z s = prime(3);
    return q.multiply(r).subtract(p.multiply(s));
  }
}
