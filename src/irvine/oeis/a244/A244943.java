package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244943 Number of length 4 0..n arrays with each partial sum starting from the beginning no more than sqrt(3) standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244943 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244943() {
    super(3, 4, Mode.LENGTH);
  }
}
