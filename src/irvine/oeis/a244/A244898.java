package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244898 Number of length n 0..3 arrays with each partial sum starting from the beginning no more than sqrt(2) standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244898 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244898() {
    super(2, 3, Mode.ALPHABET);
  }
}
