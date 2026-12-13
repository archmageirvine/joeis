package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244899 Number of length n 0..4 arrays with each partial sum starting from the beginning no more than sqrt(2) standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244899 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244899() {
    super(2, 4, Mode.ALPHABET);
  }
}
