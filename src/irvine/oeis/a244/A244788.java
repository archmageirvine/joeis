package irvine.oeis.a244;

import irvine.oeis.PartialSumDeviationSequence;

/**
 * A244788 T(n,k)=Number of length n 0..k arrays with each partial sum starting from the beginning no more than one standard deviation from its mean.
 * @author Gregory Morse
 */
public class A244788 extends PartialSumDeviationSequence {

  /** Construct the sequence. */
  public A244788() {
    super(1, 0, Mode.ARRAY);
  }
}
