package irvine.oeis.a050;

import irvine.math.predicate.Predicates;
import irvine.oeis.base.DigitalClockSequence;

/**
 * A050246 Digital clock primes.
 * @author Georg Fischer
 */
public class A050246 extends DigitalClockSequence {

  /** Construct the sequence. */
  public A050246() {
    super(false, false, Predicates.PRIME::is);
  }
}
