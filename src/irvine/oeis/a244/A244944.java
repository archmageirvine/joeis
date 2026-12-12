package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244944 Number of length 5 0..n arrays with each partial sum starting from the beginning no more than sqrt(3) standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244944 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244944() {
    super(3, 5, Mode.LENGTH);
  }
}
