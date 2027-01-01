package irvine.oeis.a356;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutivePrimeExpression;

/**
 * A356475 First of three consecutive primes p,q,r such that p*q + q*r + r*p is prime.
 * @author Gregory Morse
 */
public class A356475 extends ConsecutivePrimeExpression {

  /** Construct the sequence. */
  public A356475() {
    super(1, true, 1);
  }

  @Override
  protected Z numerator() {
    return prime(0).multiply(prime(1)).add(prime(1).multiply(prime(2))).add(prime(2).multiply(prime(0)));
  }
}
