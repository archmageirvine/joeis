package irvine.oeis.a340;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutivePrimeExpression;

/**
 * A340307 Primes of the form (p*q+r*s)/2, where p,q,r,s are consecutive primes.
 * @author Gregory Morse
 */
public class A340307 extends ConsecutivePrimeExpression {

  /** Construct the sequence. */
  public A340307() {
    super(1, false, 2);
  }

  @Override
  protected Z numerator() {
    final Z p = prime(0);
    final Z q = prime(1);
    final Z r = prime(2);
    final Z s = prime(3);
    return p.multiply(q).add(r.multiply(s));
  }
}
