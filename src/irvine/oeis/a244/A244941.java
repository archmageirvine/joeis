package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244941 Number of length 2 0..n arrays with each partial sum starting from the beginning no more than sqrt(3) standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244941 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244941() {
    super(3, 2, Mode.LENGTH);
  }
}
