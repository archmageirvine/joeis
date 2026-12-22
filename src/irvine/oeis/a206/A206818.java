package irvine.oeis.a206;

import irvine.oeis.transform.RealMergeRankSequence;

/**
 * A206818 Position of n+(n+1)/log(n+1) in the joint ranking of {j+pi(j)} and {k+(k+1)/log(k+1)}.
 * @author Gregory Morse
 */
public class A206818 extends RealMergeRankSequence {

  /** Construct the sequence. */
  public A206818() {
    super(primeEstimate(), primeIndex());
  }
}
