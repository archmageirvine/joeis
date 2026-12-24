package irvine.oeis.a094;

import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A094630 Number of 3-uniform T_0-covers on n vertices.
 * @author Sean A. Irvine
 */
public class A094630 extends EgfSequence {

  /** Construct the sequence. */
  public A094630() {
    super(0, SQ.multiply(SeriesParser.parse("exp(-x+x^2/2+x^3/3)"), Series.createSum("2^(k*(k-1)*(k-2)/6)*exp(-2^(k-1)*x^2)*x^k/k!", 0)));
  }
}
