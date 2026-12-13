package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244825 Number of length n 0..1 arrays with each partial sum starting from the beginning no more than two standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244825 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244825() {
    super(4, 1, Mode.ALPHABET);
  }
}
