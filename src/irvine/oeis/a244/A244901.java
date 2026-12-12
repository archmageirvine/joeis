package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244901 Number of length n 0..6 arrays with each partial sum starting from the beginning no more than sqrt(2) standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244901 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244901() {
    super(2, 6, Mode.ALPHABET);
  }
}
