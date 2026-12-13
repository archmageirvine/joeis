package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244939 Number of length n 0..7 arrays with each partial sum starting from the beginning no more than sqrt(3) standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244939 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244939() {
    super(3, 7, Mode.ALPHABET);
  }
}
