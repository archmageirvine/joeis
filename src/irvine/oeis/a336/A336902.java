package irvine.oeis.a336;

import irvine.oeis.DistinctCompositionMomentSequence;

/**
 * A336902 Sum of the smallest parts of all compositions of n into distinct parts.
 * @author Gregory Morse
 */
public class A336902 extends DistinctCompositionMomentSequence {

  /** Construct the sequence. */
  public A336902() {
    super(Statistic.MINIMUM);
  }
}
