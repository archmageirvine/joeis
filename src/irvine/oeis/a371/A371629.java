package irvine.oeis.a371;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A371629 If 2n = Sum 2^e(k) then a(n) = Sum e(k)^3.
 * @author Sean A. Irvine
 */
public class A371629 extends GfSequence {

  /** Construct the sequence. */
  public A371629() {
    super(1, SQ.divide(Series.createSum("(k+1)^3 * x^(2^k) / (1 + x^(2^k))", 0), SQ.oneMinusXToTheN(1)));
  }
}

