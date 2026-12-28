package irvine.oeis.a108;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.gf.GfSequence;

/**
 * A108167 Partial sums of the positive integers n according to the rule: if n is square then subtract sqrt(n) else add n.
 * @author Sean A. Irvine
 */
public class A108167 extends GfSequence {

  /** Construct the sequence. */
  public A108167() {
    super(0, SQ.subtract(SeriesParser.parse("x/(1-x)^3"), SQ.divide(Series.createSum("(k^2+k)*x^(k^2)", 1, Functions.SQRT::l), SQ.oneMinusXToTheN(1))));
  }
}
