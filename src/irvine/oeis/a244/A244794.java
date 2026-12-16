package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244794 Number of length 6 0..n arrays with each partial sum starting from the beginning no more than one standard deviation from its mean.
 * @author Gregory Morse
 */
public class A244794 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244794() {
    super(1, 6, Mode.LENGTH);
  }
}
