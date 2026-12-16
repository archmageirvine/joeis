package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244787 Number of length n 0..7 arrays with each partial sum starting from the beginning no more than one standard deviation from its mean.
 * @author Gregory Morse
 */
public class A244787 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244787() {
    super(1, 7, Mode.ALPHABET);
  }
}
