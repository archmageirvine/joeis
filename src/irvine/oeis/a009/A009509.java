package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009509 Expansion of sin(tan(x))/cos(x).
 * @author Sean A. Irvine
 */
public class A009509 extends EgfSequence {

  /** Construct the sequence. */
  public A009509() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin(tan(x))/cos(x)")));
  }
}
