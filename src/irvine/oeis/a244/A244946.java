package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244946 Number of length 7 0..n arrays with each partial sum starting from the beginning no more than sqrt(3) standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244946 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244946() {
    super(3, 7, Mode.LENGTH);
  }
}
