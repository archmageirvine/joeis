package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244795 Number of length 7 0..n arrays with each partial sum starting from the beginning no more than one standard deviation from its mean.
 * @author Gregory Morse
 */
public class A244795 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244795() {
    super(1, 7, Mode.LENGTH);
  }
}
