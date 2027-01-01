package irvine.oeis.a092;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutivePrimeExpression;

/**
 * A092728 Primes prime(k) such that prime(k)*prime(k+1)-4 is a prime.
 * @author Gregory Morse
 */
public class A092728 extends ConsecutivePrimeExpression {

  /** Construct the sequence. */
  public A092728() {
    super(1, true, 1);
  }

  @Override
  protected Z numerator() {
    return prime(0).multiply(prime(1)).subtract(4);
  }
}
