package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009588 Expansion of e.g.f. sinh(sin(tan(x))), odd powers only.
 * @author Sean A. Irvine
 */
public class A009588 extends EgfSequence {

  /** Construct the sequence. */
  public A009588() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh(sin(tan(x)))")));
  }
}
