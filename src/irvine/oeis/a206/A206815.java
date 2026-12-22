package irvine.oeis.a206;

import irvine.oeis.transform.RealMergeRankSequence;

/**
 * A206815 Position of n+pi(n) in the joint ranking of {j+pi(j)} and {k+(k+1)/log(k+1)}.
 * @author Gregory Morse
 */
public class A206815 extends RealMergeRankSequence {

  /** Construct the sequence. */
  public A206815() {
    super(primeIndex(), primeEstimate());
  }
}
