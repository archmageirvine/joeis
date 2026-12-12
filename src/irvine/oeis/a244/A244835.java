package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244835 Number of length 4 0..n arrays with each partial sum starting from the beginning no more than two standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244835 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244835() {
    super(4, 4, Mode.LENGTH);
  }
}
