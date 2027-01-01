package irvine.oeis.a355;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutivePrimeExpression;

/**
 * A355845 First of three consecutive primes p,q,r such that p*r - q^2 + q*r is prime.
 * @author Gregory Morse
 */
public class A355845 extends ConsecutivePrimeExpression {

  /** Construct the sequence. */
  public A355845() {
    super(1, true, 1);
  }

  @Override
  protected Z numerator() {
    return prime(0).add(prime(1)).multiply(prime(2)).subtract(prime(1).square());
  }
}
