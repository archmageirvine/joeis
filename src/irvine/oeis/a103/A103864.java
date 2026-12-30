package irvine.oeis.a103;

import irvine.math.predicate.Predicates;
import irvine.oeis.a101.A101267;

/**
 * A103864 a(1) = 1; a(n) = smallest positive integer not occurring earlier in sequence if n is a prime. a(n) = a(n-1)th smallest positive integer among those not occurring earlier in sequence if n is composite.
 * @author Gregory Morse
 */
public class A103864 extends A101267 {

  @Override
  protected int rank(final int n) {
    return n == 1 || Predicates.PRIME.is(n) ? 1 : term(n - 1);
  }
}
