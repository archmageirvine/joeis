package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009516 Expansion of sin(tan(x)/cos(x)).
 * @author Sean A. Irvine
 */
public class A009516 extends EgfSequence {

  /** Construct the sequence. */
  public A009516() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin((tan(x)/cos(x)))")));
  }
}
