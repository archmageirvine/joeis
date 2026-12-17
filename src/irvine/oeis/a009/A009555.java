package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009555 Expansion of e.g.f. sin(x)/cos(tan(x)) (odd powers only).
 * @author Sean A. Irvine
 */
public class A009555 extends EgfSequence {

  /** Construct the sequence. */
  public A009555() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin(x)/cos(tan(x))")));
  }
}
