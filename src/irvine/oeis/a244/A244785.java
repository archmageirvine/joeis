package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244785 Number of length n 0..5 arrays with each partial sum starting from the beginning no more than one standard deviation from its mean.
 * @author Gregory Morse
 */
public class A244785 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244785() {
    super(1, 5, Mode.ALPHABET);
  }
}
