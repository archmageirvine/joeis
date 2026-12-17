package irvine.oeis.a229;

import irvine.math.predicate.Predicates;
import irvine.oeis.base.DigitalClockSequence;

/**
 * A229107 Palindromic prime time display in hours, minutes, seconds on a six-digit 24-hour digital clock.
 * @author Georg Fischer
 */
public class A229107 extends DigitalClockSequence {

  /** Construct the sequence. */
  public A229107() {
    super(true, false, t -> Predicates.PALINDROME.is(t) && Predicates.PRIME.is(t));
  }
}
