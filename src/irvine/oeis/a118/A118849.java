package irvine.oeis.a118;

import irvine.math.predicate.Predicates;
import irvine.oeis.base.DigitalClockSequence;

/**
 * A118849 Digital clock primes such that the number of minutes past midnight is also prime.
 * @author Georg Fischer
 */
public class A118849 extends DigitalClockSequence {

  protected A118849(final boolean elapsed) {
    super(false, elapsed, t -> Predicates.PRIME.is(t) && Predicates.PRIME.is(60 * (t / 100) + t % 100));
  }

  /** Construct the sequence. */
  public A118849() {
    this(false);
  }
}
