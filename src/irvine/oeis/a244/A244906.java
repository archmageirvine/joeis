package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244906 Number of length 3 0..n arrays with each partial sum starting from the beginning no more than sqrt(2) standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244906 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244906() {
    super(2, 3, Mode.LENGTH);
  }
}
