package irvine.oeis.a276;

import irvine.math.cr.CR;
import irvine.oeis.transform.PowerRankSequence;

/**
 * A276221 Position of n^s in the joint ranking of {h} and {k^s}, s = sqrt(3), h &gt;= 1, k &gt;= 2.
 * @author Gregory Morse
 */
public class A276221 extends PowerRankSequence {

  /** Construct the sequence. */
  public A276221() {
    super(1, 1, 0, CR.valueOf(3).divide(CR.valueOf(1)).sqrt());
  }
}
