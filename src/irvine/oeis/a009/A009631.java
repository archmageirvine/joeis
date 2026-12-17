package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009631 Expansion of sinh(x)/cos(tan(x)).
 * @author Sean A. Irvine
 */
public class A009631 extends EgfSequence {

  /** Construct the sequence. */
  public A009631() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh(x)/cos(tan(x))")));
  }
}
