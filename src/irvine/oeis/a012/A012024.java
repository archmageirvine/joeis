package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012024 E.g.f. sinh(sin(arctan(x))) (odd powers only).
 * @author Sean A. Irvine
 */
public class A012024 extends EgfSequence {

  /** Construct the sequence. */
  public A012024() {
    super(1, 2, SQ.integrate(SeriesParser.parse("sinh(sin(atan(x)))")));
  }
}
