package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009756 Expansion of e.g.f. tan(x)/cos(sinh(x)), odd powers only.
 * @author Sean A. Irvine
 */
public class A009756 extends EgfSequence {

  /** Construct the sequence. */
  public A009756() {
    super(1, 2, SQ.integrate(SeriesParser.parse("tan(x)/cos(sinh(x))")));
  }
}
