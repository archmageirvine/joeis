package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009604 Expansion of e.g.f. sinh(tan(x))*cos(x), odd powers only.
 * @author Sean A. Irvine
 */
public class A009604 extends EgfSequence {

  /** Construct the sequence. */
  public A009604() {
    super(0, 2, SQ.diff(SeriesParser.parse("(sinh(tan(x))*cos(x))")));
  }
}
