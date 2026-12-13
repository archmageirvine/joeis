package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244902 Number of length n 0..7 arrays with each partial sum starting from the beginning no more than sqrt(2) standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244902 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244902() {
    super(2, 7, Mode.ALPHABET);
  }
}
