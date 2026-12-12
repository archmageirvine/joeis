package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244826 Number of length n 0..2 arrays with each partial sum starting from the beginning no more than two standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244826 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244826() {
    super(4, 2, Mode.ALPHABET);
  }
}
