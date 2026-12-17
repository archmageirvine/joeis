package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013051 Expansion of e.g.f. tanh(sinh(x)+tan(x)) (odd powers only).
 * @author Sean A. Irvine
 */
public class A013051 extends EgfSequence {

  /** Construct the sequence. */
  public A013051() {
    super(1, 2, SQ.integrate(SeriesParser.parse("tanh((sinh(x)+tan(x)))")));
  }
}
