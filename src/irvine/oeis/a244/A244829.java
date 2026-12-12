package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244829 Number of length n 0..5 arrays with each partial sum starting from the beginning no more than two standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244829 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244829() {
    super(4, 5, Mode.ALPHABET);
  }
}
