package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009553 Expansion of e.g.f. sin(x)/cos(sin(x)) (odd powers only).
 * @author Sean A. Irvine
 */
public class A009553 extends EgfSequence {

  /** Construct the sequence. */
  public A009553() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin(x)/cos(sin(x))")));
  }
}
