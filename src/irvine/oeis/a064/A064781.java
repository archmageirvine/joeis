package irvine.oeis.a064;

import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.a000.A000081;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A064781 Number of partially labeled rooted trees with n nodes (5 of which are labeled).
 * @author Sean A. Irvine
 */
public class A064781 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A064781() {
    super(5, SQ.substitute(SeriesParser.parse("(625-974*x+622*x^2-192*x^3+24*x^4)*x^5/(1-x)^9"), Series.create(new A000081())));
  }
}
