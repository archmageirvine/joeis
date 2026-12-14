package irvine.oeis.a373;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A373950 Number of integer compositions of n containing two adjacent ones and no other runs.
 * @author Sean A. Irvine
 */
public class A373950 extends GfSequence {

  /** Construct the sequence. */
  public A373950() {
    super(0, SQ.divide(SQ.monomial(2), SQ.multiply(SQ.square(SQ.subtract(SQ.one(), Series.createSum("x^k/(1+x^k)", 1))), SQ.square(SQ.onePlusXToTheN(1)))));
  }
}

