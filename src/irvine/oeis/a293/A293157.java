package irvine.oeis.a293;

import irvine.oeis.ShortChordExclusionSequence;

/**
 * A293157 Triangle read by rows: T(n,k) = number of linear chord diagrams with n chords such that every chord has length at least k (1 &lt;= k &lt;= n).
 * length at least k (1 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A293157 extends ShortChordExclusionSequence {

  /** Construct the sequence. */
  public A293157() {
    super(1, 0, false);
  }
}
