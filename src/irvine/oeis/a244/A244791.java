package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244791 Number of length 3 0..n arrays with each partial sum starting from the beginning no more than one standard deviation from its mean.
 * @author Gregory Morse
 */
public class A244791 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244791() {
    super(1, 3, Mode.LENGTH);
  }
}
