package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244837 Number of length 6 0..n arrays with each partial sum starting from the beginning no more than two standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244837 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244837() {
    super(4, 6, Mode.LENGTH);
  }
}
