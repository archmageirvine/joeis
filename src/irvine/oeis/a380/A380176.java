package irvine.oeis.a380;

import irvine.oeis.IntervalCompositionSequence;

/**
 * A380176 Number of pairs of adjacent equal parts in all gap-free compositions of n.
 * @author Gregory Morse
 */
public class A380176 extends IntervalCompositionSequence {

  /** Construct the sequence. */
  public A380176() {
    super(0, false, Mode.PAIRS);
  }
}
