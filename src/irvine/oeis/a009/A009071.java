package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009071 Expansion of e.g.f. cos(tan(x))*x, odd terms only.
 * @author Sean A. Irvine
 */
public class A009071 extends EgfSequence {

  /** Construct the sequence. */
  public A009071() {
    super(0, 2, SQ.diff(SeriesParser.parse("x*cos(tan(x))")));
  }
}
