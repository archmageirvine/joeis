package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009554 Expansion of e.g.f. sin(x)/cos(sinh(x)) (odd powers only).
 * @author Sean A. Irvine
 */
public class A009554 extends EgfSequence {

  /** Construct the sequence. */
  public A009554() {
    super(1, 2, SQ.integrate(SeriesParser.parse("sin(x)/cos(sinh(x))")));
  }
}
