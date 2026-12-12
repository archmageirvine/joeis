package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244934 Number of length n 0..2 arrays with each partial sum starting from the beginning no more than sqrt(3) standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244934 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244934() {
    super(3, 2, Mode.ALPHABET);
  }
}
