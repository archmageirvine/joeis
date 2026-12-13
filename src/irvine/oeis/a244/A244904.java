package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244904 Number of length 1 0..n arrays with each partial sum starting from the beginning no more than sqrt(2) standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244904 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244904() {
    super(2, 1, Mode.LENGTH);
  }
}
