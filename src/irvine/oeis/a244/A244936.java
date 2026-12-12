package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244936 Number of length n 0..4 arrays with each partial sum starting from the beginning no more than sqrt(3) standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244936 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244936() {
    super(3, 4, Mode.ALPHABET);
  }
}
