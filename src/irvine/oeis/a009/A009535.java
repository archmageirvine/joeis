package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009535 Expansion of e.g.f.: sin(x)*cos(tan(x)).
 * @author Sean A. Irvine
 */
public class A009535 extends EgfSequence {

  /** Construct the sequence. */
  public A009535() {
    super(0, 2, SQ.diff(SeriesParser.parse("(cos(tan(x))*sin(x))")));
  }
}
