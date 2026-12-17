package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009558 Expansion of e.g.f. sin(x)/cosh(sin(x)) (odd powers only).
 * @author Sean A. Irvine
 */
public class A009558 extends EgfSequence {

  /** Construct the sequence. */
  public A009558() {
    super(1, 2, SQ.integrate(SeriesParser.parse("sin(x)/cosh(sin(x))")));
  }
}
