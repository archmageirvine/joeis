package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244908 Number of length 5 0..n arrays with each partial sum starting from the beginning no more than sqrt(2) standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244908 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244908() {
    super(2, 5, Mode.LENGTH);
  }
}
