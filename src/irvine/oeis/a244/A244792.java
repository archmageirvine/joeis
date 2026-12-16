package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244792 Number of length 4 0..n arrays with each partial sum starting from the beginning no more than one standard deviation from its mean.
 * @author Gregory Morse
 */
public class A244792 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244792() {
    super(1, 4, Mode.LENGTH);
  }
}
