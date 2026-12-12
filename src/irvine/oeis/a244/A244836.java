package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244836 Number of length 5 0..n arrays with each partial sum starting from the beginning no more than two standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244836 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244836() {
    super(4, 5, Mode.LENGTH);
  }
}
