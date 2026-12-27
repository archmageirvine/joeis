package irvine.oeis.a123;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutivePrimeExpression;

/**
 * A123921 Primes of form p*q - 2 where p and q are consecutive primes.
 * @author Gregory Morse
 */
public class A123921 extends ConsecutivePrimeExpression {

  /** Construct the sequence. */
  public A123921() {
    super(1, false, 1);
  }

  @Override
  protected Z numerator() {
    final Z p = prime(0);
    final Z q = prime(1);
    return p.multiply(q).subtract(2);
  }
}
