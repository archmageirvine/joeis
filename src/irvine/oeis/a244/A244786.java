package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244786 Number of length n 0..6 arrays with each partial sum starting from the beginning no more than one standard deviation from its mean.
 * @author Gregory Morse
 */
public class A244786 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244786() {
    super(1, 6, Mode.ALPHABET);
  }
}
