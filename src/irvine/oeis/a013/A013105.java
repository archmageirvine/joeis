package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013105 E.g.f.: arcsin(arcsinh(x)+arctan(x)) = 2*x + 5/3!*x^3 + 201/5!*x^5 + 16767/7!*x^7 +...
 * @author Sean A. Irvine
 */
public class A013105 extends EgfSequence {

  /** Construct the sequence. */
  public A013105() {
    super(1, 2, SQ.integrate(SeriesParser.parse("asin((asinh(x)+atan(x)))")));
  }
}
