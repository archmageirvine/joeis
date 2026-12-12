package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244897 Number of length n 0..2 arrays with each partial sum starting from the beginning no more than sqrt(2) standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244897 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244897() {
    super(2, 2, Mode.ALPHABET);
  }
}
