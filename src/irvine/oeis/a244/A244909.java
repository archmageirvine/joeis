package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244909 Number of length 6 0..n arrays with each partial sum starting from the beginning no more than sqrt(2) standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244909 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244909() {
    super(2, 6, Mode.LENGTH);
  }
}
