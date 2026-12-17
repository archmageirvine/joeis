package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009057 Expansion of e.g.f. x*cos(sinh(x)) (odd powers only).
 * @author Sean A. Irvine
 */
public class A009057 extends EgfSequence {

  /** Construct the sequence. */
  public A009057() {
    super(0, 2, SQ.diff(SeriesParser.parse("x*cos(sinh(x))")));
  }
}
