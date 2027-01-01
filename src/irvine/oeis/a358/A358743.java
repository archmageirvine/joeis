package irvine.oeis.a358;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutivePrimeExpression;

/**
 * A358743 First of three consecutive primes p,q,r such that p+q-r is prime.
 * @author Gregory Morse
 */
public class A358743 extends ConsecutivePrimeExpression {

  /** Construct the sequence. */
  public A358743() {
    super(1, true, 1);
  }

  @Override
  protected Z numerator() {
    return prime(0).add(prime(1)).subtract(prime(2));
  }
}
