package irvine.oeis.a180;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutivePrimeExpression;

/**
 * A180944 Primes such that their product with the successive prime plus the next successive prime plus 1 is a prime.
 * @author Gregory Morse
 */
public class A180944 extends ConsecutivePrimeExpression {

  /** Construct the sequence. */
  public A180944() {
    super(1, true, 1);
  }

  @Override
  protected Z numerator() {
    return prime(0).multiply(prime(1)).add(prime(2)).add(1);
  }
}
