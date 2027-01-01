package irvine.oeis.a403;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A403823 Primes p such that 6p+3 is abundant.
 * @author Sean A. Irvine
 */
public class A403823 extends FilterSequence {

  /** Construct the sequence. */
  public A403823() {
    super(1, new A000040(), p -> Predicates.ABUNDANT.is(p.multiply(6).add(3)));
  }
}
