package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244938 Number of length n 0..6 arrays with each partial sum starting from the beginning no more than sqrt(3) standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244938 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244938() {
    super(3, 6, Mode.ALPHABET);
  }
}
