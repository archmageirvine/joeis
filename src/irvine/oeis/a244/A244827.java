package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244827 Number of length n 0..3 arrays with each partial sum starting from the beginning no more than two standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244827 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244827() {
    super(4, 3, Mode.ALPHABET);
  }
}
