package irvine.oeis.a273;

import irvine.math.predicate.Predicates;

/**
 * A273997 Number of endofunctions on [n] whose cycle lengths are squares.
 * @author Gregory Morse
 */
public class A273997 extends A273994 {

  /** Construct the sequence. */
  public A273997() {
    super(Predicates.SQUARE::is);
  }
}
