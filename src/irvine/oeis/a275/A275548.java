package irvine.oeis.a275;

import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.gf.GfSequence;

/**
 * A275548 Number of compositions of n if only the order of the odd numbers matter.
 * @author Sean A. Irvine
 */
public class A275548 extends GfSequence {

  /** Construct the sequence. */
  public A275548() {
    super(0, SQ.divide(Series.createProduct("1/(1 - x^(2*k))", 2, k -> k / 2), SeriesParser.parse("1 - x - x^2")));
  }
}
