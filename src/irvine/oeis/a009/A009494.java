package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009494 Expansion of e.g.f. sin(sinh(x))/cos(x), odd powers only.
 * @author Sean A. Irvine
 */
public class A009494 extends EgfSequence {

  /** Construct the sequence. */
  public A009494() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin(sinh(x))/cos(x)")));
  }
}
