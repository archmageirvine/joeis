package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244830 Number of length n 0..6 arrays with each partial sum starting from the beginning no more than two standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244830 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244830() {
    super(4, 6, Mode.ALPHABET);
  }
}
