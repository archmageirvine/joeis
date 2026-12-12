package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244942 Number of length 3 0..n arrays with each partial sum starting from the beginning no more than sqrt(3) standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244942 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244942() {
    super(3, 3, Mode.LENGTH);
  }
}
