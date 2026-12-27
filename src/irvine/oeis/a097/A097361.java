package irvine.oeis.a097;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutivePrimeExpression;

/**
 * A097361 Primes of the form 2(p+q) - 1, where p and q are consecutive primes.
 * @author Gregory Morse
 */
public class A097361 extends ConsecutivePrimeExpression {

  /** Construct the sequence. */
  public A097361() {
    super(1, false, 1);
  }

  @Override
  protected Z numerator() {
    final Z p = prime(0);
    final Z q = prime(1);
    return p.add(q).multiply2().subtract(1);
  }
}
