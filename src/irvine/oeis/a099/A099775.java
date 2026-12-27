package irvine.oeis.a099;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutivePrimeExpression;

/**
 * A099775 Primes of the form pq - 6, where p and q are consecutive primes.
 * @author Gregory Morse
 */
public class A099775 extends ConsecutivePrimeExpression {

  /** Construct the sequence. */
  public A099775() {
    super(1, false, 1);
  }

  @Override
  protected Z numerator() {
    final Z p = prime(0);
    final Z q = prime(1);
    return p.multiply(q).subtract(6);
  }
}
