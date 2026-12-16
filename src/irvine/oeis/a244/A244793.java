package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244793 Number of length 5 0..n arrays with each partial sum starting from the beginning no more than one standard deviation from its mean.
 * @author Gregory Morse
 */
public class A244793 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244793() {
    super(1, 5, Mode.LENGTH);
  }
}
