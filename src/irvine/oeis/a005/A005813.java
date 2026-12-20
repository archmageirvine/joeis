package irvine.oeis.a005;

import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A005813 Molien series for 6-dimensional complex representation of double cover of J2.
 * @author Sean A. Irvine
 */
public class A005813 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A005813() {
    super(0, SQ.divide(Series.toQ(Series.create(1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 3, 4, 3, 4, 3, 4, 3, 4, 4, 4, 4, 4, 4, 4, 4, 3, 3, 3, 3, 2, 2, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1)),
      SeriesParser.parse("(1-x^6)*(1-x^10)*(1-x^12)*(1-x^14)*(1-x^15)*(1-x^16)")));
  }
}
