package irvine.oeis.a398;

import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.gf.GfSequence;

/**
 * A398101 Number of inequivalent n X n symmetric nonnegative integer matrices with each row sum nonzero and at most 2, up to simultaneous row and column permutations.
 * @author Sean A. Irvine
 */
public class A398101 extends GfSequence {

  /** Construct the sequence. */
  public A398101() {
    super(0, SQ.divide(SeriesParser.parse("(1-x)^2"), SQ.pow(Series.createProduct("1-x^k", 1), 4)));
  }
}
