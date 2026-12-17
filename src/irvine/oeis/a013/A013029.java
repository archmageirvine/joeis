package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013029 E.g.f. (in x^2) is arctan(sinh(x)+sin(x)).
 * @author Sean A. Irvine
 */
public class A013029 extends EgfSequence {

  /** Construct the sequence. */
  public A013029() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan((sinh(x)+sin(x)))")));
  }
}
