package irvine.oeis.a374;

import irvine.oeis.IntervalCompositionSequence;

/**
 * A374727 Number of n-color complete compositions of n.
 * @author Gregory Morse
 */
public class A374727 extends IntervalCompositionSequence {

  /** Construct the sequence. */
  public A374727() {
    super(1, true, Mode.COLORED);
  }
}
