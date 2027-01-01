package irvine.oeis.a340;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutivePrimeExpression;

/**
 * A340759 Primes p such that 2*p+3*q is prime, where q is the next prime after p.
 * @author Gregory Morse
 */
public class A340759 extends ConsecutivePrimeExpression {

  /** Construct the sequence. */
  public A340759() {
    super(1, true, 1);
  }

  @Override
  protected Z numerator() {
    return prime(0).multiply2().add(prime(1).multiply(3));
  }
}
