package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244834 Number of length 3 0..n arrays with each partial sum starting from the beginning no more than two standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244834 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244834() {
    super(4, 3, Mode.LENGTH);
  }
}
