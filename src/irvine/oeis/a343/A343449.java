package irvine.oeis.a343;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutivePrimeExpression;

/**
 * A343449 Primes of the form p+q*(r+s), where p,q,r,s are consecutive primes.
 * @author Gregory Morse
 */
public class A343449 extends ConsecutivePrimeExpression {

  /** Construct the sequence. */
  public A343449() {
    super(1, false, 1);
  }

  @Override
  protected Z numerator() {
    final Z p = prime(0);
    final Z q = prime(1);
    final Z r = prime(2);
    final Z s = prime(3);
    return p.add(q.multiply(r.add(s)));
  }
}
