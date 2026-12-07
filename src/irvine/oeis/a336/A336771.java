package irvine.oeis.a336;

import irvine.oeis.DistinctCompositionMomentSequence;

/**
 * A336771 Total sum of the left-to-right maxima in all compositions of n into distinct parts.
 * @author Gregory Morse
 */
public class A336771 extends DistinctCompositionMomentSequence {

  /** Construct the sequence. */
  public A336771() {
    super(Statistic.RECORD_MAXIMA);
  }
}
