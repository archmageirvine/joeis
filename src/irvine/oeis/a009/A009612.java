package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009612 Expansion of e.g.f. sinh(tan(x)/cos(x)), odd powers only.
 * @author Sean A. Irvine
 */
public class A009612 extends EgfSequence {

  /** Construct the sequence. */
  public A009612() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh((tan(x)/cos(x)))")));
  }
}
