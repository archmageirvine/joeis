package irvine.oeis.a356;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutivePrimeExpression;

/**
 * A356471 First of 5 consecutive primes p,q,r,s,t such that p*q+ q*r + r*s + s*t + t*p is prime.
 * @author Gregory Morse
 */
public class A356471 extends ConsecutivePrimeExpression {

  /** Construct the sequence. */
  public A356471() {
    super(1, true, 1);
  }

  @Override
  protected Z numerator() {
    return prime(0).multiply(prime(1)).add(prime(1).multiply(prime(2))).add(prime(2).multiply(prime(3))).add(prime(3).multiply(prime(4))).add(prime(4).multiply(prime(0)));
  }
}
