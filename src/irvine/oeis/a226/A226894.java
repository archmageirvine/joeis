package irvine.oeis.a226;

import irvine.oeis.transform.RealMergeRankSequence;

/**
 * A226894 Position of n-th harmonic number H(n) in the joint ranking of {H(k)} and {log k}, for k &gt;= 1; complement of A226896.
 * @author Gregory Morse
 */
public class A226894 extends RealMergeRankSequence {

  /** Construct the sequence. */
  public A226894() {
    super(harmonics(), logarithms());
  }
}
