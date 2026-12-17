package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009757 Expansion of e.g.f. tan(x)/cos(tan(x)), odd powers only.
 * @author Sean A. Irvine
 */
public class A009757 extends EgfSequence {

  /** Construct the sequence. */
  public A009757() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan(x)/cos(tan(x))")));
  }
}
