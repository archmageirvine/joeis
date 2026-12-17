package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009630 Expansion of sinh(x)/cos(sin(x)).
 * @author Sean A. Irvine
 */
public class A009630 extends EgfSequence {

  /** Construct the sequence. */
  public A009630() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh(x)/cos(sin(x))")));
  }
}
