package irvine.oeis.a340;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutivePrimeExpression;

/**
 * A340308 Primes p such that (p*q+r*s)/2 is prime, where q,r,s are the next 3 primes after p.
 * @author Gregory Morse
 */
public class A340308 extends ConsecutivePrimeExpression {

  /** Construct the sequence. */
  public A340308() {
    super(1, true, 2);
  }

  @Override
  protected Z numerator() {
    return prime(0).multiply(prime(1)).add(prime(2).multiply(prime(3)));
  }
}
