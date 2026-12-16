package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244790 Number of length 2 0..n arrays with each partial sum starting from the beginning no more than one standard deviation from its mean.
 * @author Gregory Morse
 */
public class A244790 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244790() {
    super(1, 2, Mode.LENGTH);
  }
}
