package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009758 Expansion of e.g.f. tan(x)/cos(tanh(x)) (odd powers only).
 * @author Sean A. Irvine
 */
public class A009758 extends EgfSequence {

  /** Construct the sequence. */
  public A009758() {
    super(1, 2, SQ.integrate(SeriesParser.parse("tan(x)/cos(tanh(x))")));
  }
}
