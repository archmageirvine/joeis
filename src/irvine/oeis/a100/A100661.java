package irvine.oeis.a100;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.gf.GfSequence;

/**
 * A100661 Quet transform of A006519 (see A101387 for definition). Also, least k such that n+k has at most k ones in its binary representation.
 * @author Sean A. Irvine
 */
public class A100661 extends GfSequence {

  /** Construct the sequence. */
  public A100661() {
    super(1, SQ.multiply(SeriesParser.parse("x/(1-x)^2"), SQ.subtract(SQ.multiply(SeriesParser.parse("2*(1-x)"), Series.createProduct("1+x^(2^k-1)", 1, k -> Functions.DIGIT_LENGTH.l(2, k))), SQ.one())));
  }
}
