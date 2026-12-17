package irvine.oeis.a118;

import irvine.math.predicate.Predicates;
import irvine.oeis.base.DigitalClockSequence;

/**
 * A118848 Number of minutes past midnight represented by A050246(n).
 * @author Georg Fischer
 */
public class A118848 extends DigitalClockSequence {

  /** Construct the sequence. */
  public A118848() {
    super(false, true, Predicates.PRIME::is);
  }
}
