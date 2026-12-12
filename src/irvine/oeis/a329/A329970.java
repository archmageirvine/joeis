package irvine.oeis.a329;

import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.gf.GfSequence;

/**
 * A329970 a(n) = (-1)^(n + 1) * n * ceiling(n/2) + Sum_{k=1..n} (-1)^k * k^2 * floor(n/k).
 * @author Sean A. Irvine
 */
public class A329970 extends GfSequence {

  /** Construct the sequence. */
  public A329970() {
    super(1, SQ.add(SeriesParser.parse("x * (1 - x + 2*x^2) / ((1 - x)^2 * (1 + x)^3)"),
      SQ.multiply(SeriesParser.parse("1/(1 - x)"), Series.createSum("(-1)^k * k^2 * x^k / (1 - x^k)", 1))));
  }
}
