package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244935 Number of length n 0..3 arrays with each partial sum starting from the beginning no more than sqrt(3) standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244935 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244935() {
    super(3, 3, Mode.ALPHABET);
  }
}
