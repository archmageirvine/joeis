package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244907 Number of length 4 0..n arrays with each partial sum starting from the beginning no more than sqrt(2) standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244907 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244907() {
    super(2, 4, Mode.LENGTH);
  }
}
