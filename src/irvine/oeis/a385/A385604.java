package irvine.oeis.a385;

import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.gf.GfSequence;

/**
 * A385604 Number of compositions of n such that the odd parts are weakly increasing.
 * @author Sean A. Irvine
 */
public class A385604 extends GfSequence {

  /** Construct the sequence. */
  public A385604() {
    super(0, SQ.divide(SeriesParser.parse("(1 - x^2)/(1 - 2*x^2)"), Series.createProduct("1 - x^(2*k + 1) * (1 - x^2)/(1 - 2*x^2)", 0)));
  }
}
