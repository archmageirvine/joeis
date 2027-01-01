package irvine.oeis.a129;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutivePrimeExpression;

/**
 * A129899 Smaller member p of a pair of consecutive primes (p,q) such that p^2 + q^2 is ten times a prime number.
 * @author Gregory Morse
 */
public class A129899 extends ConsecutivePrimeExpression {

  /** Construct the sequence. */
  public A129899() {
    super(1, true, 10);
  }

  @Override
  protected Z numerator() {
    return prime(0).square().add(prime(1).square());
  }
}
