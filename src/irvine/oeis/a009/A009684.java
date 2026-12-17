package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009684 Expansion of tan(sinh(x))/cos(x) (odd powers only).
 * @author Sean A. Irvine
 */
public class A009684 extends EgfSequence {

  /** Construct the sequence. */
  public A009684() {
    super(1, 2, SQ.integrate(SeriesParser.parse("tan(sinh(x))/cos(x)")));
  }
}
