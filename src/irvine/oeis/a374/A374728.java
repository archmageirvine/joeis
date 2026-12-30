package irvine.oeis.a374;

import irvine.oeis.IntervalCompositionSequence;

/**
 * A374728 Number of n-color gap-free compositions of n.
 * @author Gregory Morse
 */
public class A374728 extends IntervalCompositionSequence {

  /** Construct the sequence. */
  public A374728() {
    super(1, false, Mode.COLORED);
  }
}
