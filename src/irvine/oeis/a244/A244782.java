package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244782 Number of length n 0..2 arrays with each partial sum starting from the beginning no more than one standard deviation from its mean.
 * @author Gregory Morse
 */
public class A244782 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244782() {
    super(1, 2, Mode.ALPHABET);
  }
}
