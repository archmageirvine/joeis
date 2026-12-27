package irvine.oeis.a124;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutivePrimeExpression;

/**
 * A124684 Primes of the form (p*q - 2)/5 where p and q are successive primes.
 * @author Gregory Morse
 */
public class A124684 extends ConsecutivePrimeExpression {

  /** Construct the sequence. */
  public A124684() {
    super(1, false, 5);
  }

  @Override
  protected Z numerator() {
    final Z p = prime(0);
    final Z q = prime(1);
    return p.multiply(q).subtract(2);
  }
}
