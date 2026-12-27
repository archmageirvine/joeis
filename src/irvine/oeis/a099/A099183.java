package irvine.oeis.a099;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutivePrimeExpression;

/**
 * A099183 Primes of the form p^2 + p - q, where p and q are consecutive primes.
 * @author Gregory Morse
 */
public class A099183 extends ConsecutivePrimeExpression {

  /** Construct the sequence. */
  public A099183() {
    super(1, false, 1);
  }

  @Override
  protected Z numerator() {
    final Z p = prime(0);
    final Z q = prime(1);
    return p.square().add(p).subtract(q);
  }
}
