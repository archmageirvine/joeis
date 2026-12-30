package irvine.oeis.a382;

import irvine.math.predicate.Predicates;
import irvine.oeis.a381.A381902;

/**
 * A382091 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest unused positive number such that a(n) shares a factor with a(n-1) while the total number of prime terms of the form 4*k + 1 is never less than those of the form 4*k + 3.
 * @author Gregory Morse
 */
public class A382091 extends A381902 {

  @Override
  protected int statistic(final int k) {
    return (k & 1) == 0 || !Predicates.PRIME.is(k) ? 0 : (k & 3) == 1 ? 1 : -1;
  }

  @Override
  protected boolean allowed(final long balance) {
    return balance >= 0;
  }
}
