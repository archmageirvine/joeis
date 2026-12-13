package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244903 T(n,k)=Number of length n 0..k arrays with each partial sum starting from the beginning no more than sqrt(2) standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244903 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244903() {
    super(2, 0, Mode.ARRAY);
  }
}
