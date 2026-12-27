package irvine.oeis.a098;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutivePrimeExpression;

/**
 * A098973 Primes of the form 5p - 2q where p and q are successive primes (p&lt;q) ordered by increasing p.
 * @author Gregory Morse
 */
public class A098973 extends ConsecutivePrimeExpression {

  /** Construct the sequence. */
  public A098973() {
    super(1, false, 1);
  }

  @Override
  protected Z numerator() {
    final Z p = prime(0);
    final Z q = prime(1);
    return p.multiply(5).subtract(q.multiply2());
  }
}
