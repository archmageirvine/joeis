package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244833 Number of length 2 0..n arrays with each partial sum starting from the beginning no more than two standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244833 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244833() {
    super(4, 2, Mode.LENGTH);
  }
}
