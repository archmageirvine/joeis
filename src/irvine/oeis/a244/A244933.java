package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244933 Number of length n 0..1 arrays with each partial sum starting from the beginning no more than sqrt(3) standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244933 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244933() {
    super(3, 1, Mode.ALPHABET);
  }
}
