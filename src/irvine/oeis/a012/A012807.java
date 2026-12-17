package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012807 Expansion of e.g.f. sinh(sec(x)*arctan(x)) (only odd powers).
 * @author Sean A. Irvine
 */
public class A012807 extends EgfSequence {

  /** Construct the sequence. */
  public A012807() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh((sec(x)*atan(x)))")));
  }
}
