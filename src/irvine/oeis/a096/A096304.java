package irvine.oeis.a096;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.gf.GfSequence;

/**
 * A096304 Numbers k such that 3k does not divide (6k-4)!/((3k-2)!*(3k-1)!).
 * @author Sean A. Irvine
 */
public class A096304 extends GfSequence {

  /** Construct the sequence. */
  public A096304() {
    super(1, SQ.add(SeriesParser.parse("x*(1+2*x)/(1-x^3)"), SQ.divide(Series.createSum("3*(3^k * x^(3*2^k) / (1 + x^(3*2^k)))", 0, k -> Functions.DIGIT_LENGTH.l(2, k)), SQ.oneMinusXToTheN(1))));
  }
}
