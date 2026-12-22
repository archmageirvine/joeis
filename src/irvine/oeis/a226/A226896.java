package irvine.oeis.a226;

import irvine.oeis.transform.RealMergeRankSequence;

/**
 * A226896 Position of log n in the joint ranking of harmonic numbers H(k) and {log k}, for k &gt;= 1; complement of A226894.
 * @author Gregory Morse
 */
public class A226896 extends RealMergeRankSequence {

  /** Construct the sequence. */
  public A226896() {
    super(logarithms(), harmonics());
  }
}
