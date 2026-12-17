package irvine.oeis.a122;

import irvine.math.predicate.Predicates;
import irvine.oeis.base.DigitalClockSequence;

/**
 * A122541 Squares that can be seen on a digital clock.
 * @author Georg Fischer
 */
public class A122541 extends DigitalClockSequence {

  /** Construct the sequence. */
  public A122541() {
    super(false, false, Predicates.SQUARE::is);
  }
}
