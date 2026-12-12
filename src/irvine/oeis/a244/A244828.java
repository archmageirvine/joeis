package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244828 Number of length n 0..4 arrays with each partial sum starting from the beginning no more than two standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244828 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244828() {
    super(4, 4, Mode.ALPHABET);
  }
}
