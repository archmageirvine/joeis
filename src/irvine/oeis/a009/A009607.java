package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009607 Expansion of e.g.f. sinh(tan(x))/cos(x), odd powers only.
 * @author Sean A. Irvine
 */
public class A009607 extends EgfSequence {

  /** Construct the sequence. */
  public A009607() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh(tan(x))/cos(x)")));
  }
}
