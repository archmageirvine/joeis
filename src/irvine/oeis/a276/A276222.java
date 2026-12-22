package irvine.oeis.a276;

import irvine.math.cr.CR;
import irvine.oeis.transform.PowerRankSequence;

/**
 * A276222 Position of n^s in the joint ranking of {h} and {k^s}, h &gt;= 1, k &gt;= 2, s = golden ratio = (1+sqrt(5))/2.
 * @author Gregory Morse
 */
public class A276222 extends PowerRankSequence {

  /** Construct the sequence. */
  public A276222() {
    super(1, 1, 0, CR.PHI);
  }
}
