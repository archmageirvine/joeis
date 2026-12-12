package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244940 T(n,k)=Number of length n 0..k arrays with each partial sum starting from the beginning no more than sqrt(3) standard deviations from its mean.
 * @author Gregory Morse
 */
public class A244940 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244940() {
    super(3, 0, Mode.ARRAY);
  }
}
