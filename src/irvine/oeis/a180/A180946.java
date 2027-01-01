package irvine.oeis.a180;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutivePrimeExpression;

/**
 * A180946 Primes p such that p(i)*p(i+1)+p(i+2)+p(i+3) is a prime.
 * @author Gregory Morse
 */
public class A180946 extends ConsecutivePrimeExpression {

  /** Construct the sequence. */
  public A180946() {
    super(1, true, 1);
  }

  @Override
  protected Z numerator() {
    return prime(0).multiply(prime(1)).add(prime(2)).add(prime(3));
  }
}
