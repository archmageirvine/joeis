package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009658 Expansion of tan(sin(sinh(x))).
 * @author Sean A. Irvine
 */
public class A009658 extends EgfSequence {

  /** Construct the sequence. */
  public A009658() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan(sin(sinh(x)))")));
  }
}
