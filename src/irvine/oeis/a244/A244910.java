package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244910 Number of length 7 0..n arrays with each partial sum starting from the beginning no more than sqrt(2) standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244910 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244910() {
    super(2, 7, Mode.LENGTH);
  }
}
