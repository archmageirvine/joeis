package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244783 Number of length n 0..3 arrays with each partial sum starting from the beginning no more than one standard deviation from its mean.
 * @author Gregory Morse
 */
public class A244783 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244783() {
    super(1, 3, Mode.ALPHABET);
  }
}
