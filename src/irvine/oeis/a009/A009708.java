package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009708 Expansion of tan(tan(x)/cos(x)).
 * @author Sean A. Irvine
 */
public class A009708 extends EgfSequence {

  /** Construct the sequence. */
  public A009708() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan((tan(x)/cos(x)))")));
  }
}
