package irvine.oeis.a276;

import irvine.math.cr.CR;
import irvine.oeis.transform.PowerRankSequence;

/**
 * A276219 Position of n^s in the joint ranking of {h} and {k^s}, where s = sqrt(2), h &gt;= 1, k &gt;= 2.
 * @author Gregory Morse
 */
public class A276219 extends PowerRankSequence {

  /** Construct the sequence. */
  public A276219() {
    super(2, 0, -1, CR.valueOf(2).divide(CR.valueOf(1)).sqrt());
  }
}
