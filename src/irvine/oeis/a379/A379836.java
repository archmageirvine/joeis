package irvine.oeis.a379;

import irvine.oeis.IntervalCompositionSequence;

/**
 * A379836 Number of pairs of adjacent equal parts in all complete compositions of n.
 * @author Gregory Morse
 */
public class A379836 extends IntervalCompositionSequence {

  /** Construct the sequence. */
  public A379836() {
    super(0, true, Mode.PAIRS);
  }
}
