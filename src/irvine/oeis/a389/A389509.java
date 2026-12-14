package irvine.oeis.a389;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A389509 Number of integer compositions of n whose maximal runs R all satisfy length(R) &gt;= first(R).
 * @author Sean A. Irvine
 */
public class A389509 extends GfSequence {

  /** Construct the sequence. */
  public A389509() {
    super(0, SQ.inverse(SQ.subtract(SQ.one(), Series.createSum("x^(k^2)/(1 - x^k + x^(k^2))", 1))));
  }
}
