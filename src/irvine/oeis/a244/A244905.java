package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244905 Number of length 2 0..n arrays with each partial sum starting from the beginning no more than sqrt(2) standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244905 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244905() {
    super(2, 2, Mode.LENGTH);
  }
}
