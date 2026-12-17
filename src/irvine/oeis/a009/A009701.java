package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009701 Expansion of e.g.f. tan(tan(x))/cos(x), odd powers only.
 * @author Sean A. Irvine
 */
public class A009701 extends EgfSequence {

  /** Construct the sequence. */
  public A009701() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan(tan(x))/cos(x)")));
  }
}
