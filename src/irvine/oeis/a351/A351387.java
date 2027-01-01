package irvine.oeis.a351;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutivePrimeExpression;

/**
 * A351387 Primes p such that if q is the next prime, (p+q)/5+5 is prime.
 * @author Gregory Morse
 */
public class A351387 extends ConsecutivePrimeExpression {

  /** Construct the sequence. */
  public A351387() {
    super(1, true, 5);
  }

  @Override
  protected Z numerator() {
    return prime(0).add(prime(1)).add(25);
  }
}
