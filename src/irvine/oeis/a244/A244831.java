package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244831 Number of length n 0..7 arrays with each partial sum starting from the beginning no more than two standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244831 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244831() {
    super(4, 7, Mode.ALPHABET);
  }
}
