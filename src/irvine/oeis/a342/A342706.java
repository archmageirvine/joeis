package irvine.oeis.a342;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutivePrimeExpression;

/**
 * A342706 Primes of the form (p^2 - p*q + q^2)/3, where p and q are consecutive primes.
 * @author Gregory Morse
 */
public class A342706 extends ConsecutivePrimeExpression {

  /** Construct the sequence. */
  public A342706() {
    super(1, false, 3);
  }

  @Override
  protected Z numerator() {
    final Z p = prime(0);
    final Z q = prime(1);
    return p.square().subtract(p.multiply(q)).add(q.square());
  }
}
