package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244832 T(n,k) = Number of length n 0..k arrays with each partial sum starting from the beginning no more than two standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244832 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244832() {
    super(4, 0, Mode.ARRAY);
  }
}
