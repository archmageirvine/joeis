package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244896 Number of length n 0..1 arrays with each partial sum starting from the beginning no more than sqrt(2) standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244896 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244896() {
    super(2, 1, Mode.ALPHABET);
  }
}
