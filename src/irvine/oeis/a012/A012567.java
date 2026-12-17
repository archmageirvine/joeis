package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012567 E.g.f.: arctan(sinh(x)*cos(x)) = x - 4/3!*x^3 + 60/5!*x^5 - 2784/7!*x^7 + 225680/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012567 extends EgfSequence {

  /** Construct the sequence. */
  public A012567() {
    super(1, 2, SQ.integrate(SeriesParser.parse("atan((sinh(x)*cos(x)))")));
  }
}
