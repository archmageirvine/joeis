package irvine.oeis.a103;

import irvine.math.predicate.Predicates;
import irvine.oeis.a101.A101267;

/**
 * A103865 a(1) = 1; a(n) is the smallest positive integer not occurring earlier in the sequence if n is a composite. a(n) = a(n-1)th smallest positive integer among those not occurring earlier in the sequence if n is prime.
 * @author Gregory Morse
 */
public class A103865 extends A101267 {

  @Override
  protected int rank(final int n) {
    return Predicates.PRIME.is(n) ? term(n - 1) : 1;
  }
}
