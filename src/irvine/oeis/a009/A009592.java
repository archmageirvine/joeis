package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009592 Expansion of e.g.f. sinh(sin(x))/cos(x) (odd powers only).
 * @author Sean A. Irvine
 */
public class A009592 extends EgfSequence {

  /** Construct the sequence. */
  public A009592() {
    super(1, 2, SQ.integrate(SeriesParser.parse("sinh(sin(x))/cos(x)")));
  }
}
