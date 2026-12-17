package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009680 E.g.f. tan(sinh(x))*cos(x) (odd powers only).
 * @author Sean A. Irvine
 */
public class A009680 extends EgfSequence {

  /** Construct the sequence. */
  public A009680() {
    super(1, 2, SQ.integrate(SeriesParser.parse("tan(sinh(x))*cos(x)")));
  }
}
