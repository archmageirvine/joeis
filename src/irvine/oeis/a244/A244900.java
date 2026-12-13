package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244900 Number of length n 0..5 arrays with each partial sum starting from the beginning no more than sqrt(2) standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244900 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244900() {
    super(2, 5, Mode.ALPHABET);
  }
}
