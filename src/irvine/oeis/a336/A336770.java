package irvine.oeis.a336;

import irvine.oeis.DistinctCompositionMomentSequence;

/**
 * A336770 Total sum of the left-to-right minima in all compositions of n into distinct parts.
 * @author Gregory Morse
 */
public class A336770 extends DistinctCompositionMomentSequence {

  /** Construct the sequence. */
  public A336770() {
    super(Statistic.RECORD_MINIMA);
  }
}
