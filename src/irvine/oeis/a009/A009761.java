package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009761 Expansion of e.g.f. tan(x)/cosh(sin(x)), odd powers only.
 * @author Sean A. Irvine
 */
public class A009761 extends EgfSequence {

  /** Construct the sequence. */
  public A009761() {
    super(1, 2, SQ.integrate(SeriesParser.parse("tan(x)/cosh(sin(x))")));
  }
}
