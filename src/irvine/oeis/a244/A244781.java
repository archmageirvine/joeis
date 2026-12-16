package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244781 Number of length n 0..1 arrays with each partial sum starting from the beginning no more than one standard deviation from its mean.
 * @author Gregory Morse
 */
public class A244781 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244781() {
    super(1, 1, Mode.ALPHABET);
  }
}
