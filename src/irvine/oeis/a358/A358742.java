package irvine.oeis.a358;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutivePrimeExpression;

/**
 * A358742 First of three consecutive primes p,q,r such that p^3 + q^3 - r^3 is prime.
 * @author Gregory Morse
 */
public class A358742 extends ConsecutivePrimeExpression {

  /** Construct the sequence. */
  public A358742() {
    super(1, true, 1);
  }

  @Override
  protected Z numerator() {
    return prime(0).pow(3).add(prime(1).pow(3)).subtract(prime(2).pow(3));
  }
}
