package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244784 Number of length n 0..4 arrays with each partial sum starting from the beginning no more than one standard deviation from its mean.
 * @author Gregory Morse
 */
public class A244784 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244784() {
    super(1, 4, Mode.ALPHABET);
  }
}
