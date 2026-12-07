package irvine.oeis.a336;

import irvine.oeis.DistinctCompositionMomentSequence;

/**
 * A336903 Sum of the largest parts of all compositions of n into distinct parts.
 * @author Gregory Morse
 */
public class A336903 extends DistinctCompositionMomentSequence {

  /** Construct the sequence. */
  public A336903() {
    super(Statistic.MAXIMUM);
  }
}
