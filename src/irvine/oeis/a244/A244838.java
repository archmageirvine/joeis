package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244838 Number of length 7 0..n arrays with each partial sum starting from the beginning no more than two standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244838 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244838() {
    super(4, 7, Mode.LENGTH);
  }
}
