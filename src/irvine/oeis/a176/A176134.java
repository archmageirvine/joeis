package irvine.oeis.a176;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutivePrimeExpression;

/**
 * A176134 Primes p of the form |prime(n+2)^2-prime(n+1)^2-prime(n)^2|, (absolute values).
 * @author Gregory Morse
 */
public class A176134 extends ConsecutivePrimeExpression {

  /** Construct the sequence. */
  public A176134() {
    super(1, false, 1);
  }

  @Override
  protected Z numerator() {
    return prime(2).square().subtract(prime(1).square()).subtract(prime(0).square()).abs();
  }
}
