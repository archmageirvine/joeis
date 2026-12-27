package irvine.oeis.a129;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutivePrimeExpression;

/**
 * A129541 Primes of the form p^2 + q^2 + A007918(p + q) - p - q, where p and q are consecutive primes.
 * @author Gregory Morse
 */
public class A129541 extends ConsecutivePrimeExpression {

  /** Construct the sequence. */
  public A129541() {
    super(1, false, 1);
  }

  @Override
  protected Z numerator() {
    final Z p = prime(0);
    final Z q = prime(1);
    return p.square().add(q.square()).add(Functions.NEXT_PRIME.z(p.add(q).subtract(1))).subtract(p).subtract(q);
  }
}
