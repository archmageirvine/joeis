package irvine.oeis.a344;

import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.gf.GfSequence;

/**
 * A344741 Number of integer partitions of 2n with reverse-alternating sum -2.
 * @author Sean A. Irvine
 */
public class A344741 extends GfSequence {

  /** Construct the sequence. */
  public A344741() {
    super(0, SQ.divide(SeriesParser.parse("x^2 - x^4 + x^5"), SQ.multiply(SeriesParser.parse("(1-x)*(1-x^2)"), Series.createProduct("1-x^k", 1))));
  }
}
