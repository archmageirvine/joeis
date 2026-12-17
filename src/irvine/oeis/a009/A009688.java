package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009688 Expansion of tan(sinh(x)/cos(x)).
 * @author Sean A. Irvine
 */
public class A009688 extends EgfSequence {

  /** Construct the sequence. */
  public A009688() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan((sinh(x)/cos(x)))")));
  }
}
