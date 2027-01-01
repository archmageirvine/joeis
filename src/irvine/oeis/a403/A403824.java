package irvine.oeis.a403;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A403824 Primes p such that 6p+4 is abundant.
 * @author Sean A. Irvine
 */
public class A403824 extends FilterSequence {

  /** Construct the sequence. */
  public A403824() {
    super(1, new A000040(), p -> Predicates.ABUNDANT.is(p.multiply(6).add(4)));
  }
}
