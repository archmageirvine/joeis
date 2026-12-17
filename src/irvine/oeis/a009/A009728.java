package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009728 Expansion of tan(x)*cos(sinh(x)).
 * @author Sean A. Irvine
 */
public class A009728 extends EgfSequence {

  /** Construct the sequence. */
  public A009728() {
    super(0, 2, SQ.diff(SeriesParser.parse("(cos(sinh(x))*tan(x))")));
  }
}
