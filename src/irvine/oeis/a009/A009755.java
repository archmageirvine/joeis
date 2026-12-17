package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009755 Expansion of e.g.f. tan(x)/cos(sin(x)), odd powers only.
 * @author Sean A. Irvine
 */
public class A009755 extends EgfSequence {

  /** Construct the sequence. */
  public A009755() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan(x)/cos(sin(x))")));
  }
}
