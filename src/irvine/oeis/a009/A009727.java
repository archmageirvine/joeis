package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009727 Expansion of tan(x)*cos(sin(x)).
 * @author Sean A. Irvine
 */
public class A009727 extends EgfSequence {

  /** Construct the sequence. */
  public A009727() {
    super(0, 2, SQ.diff(SeriesParser.parse("(cos(sin(x))*tan(x))")));
  }
}
