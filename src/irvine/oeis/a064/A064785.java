package irvine.oeis.a064;

import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.a000.A000081;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A064785 Number of partially labeled trees with n nodes (6 of which are labeled).
 * @author Sean A. Irvine
 */
public class A064785 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A064785() {
    super(6, SQ.substitute(SeriesParser.parse("(1296-2633*x+2128*x^2-806*x^3+120*x^4)*x^6/(1-x)^9"), Series.create(new A000081())));
  }
}
