package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009587 Expansion of e.g.f. sinh(sin(sin(x))).
 * @author Sean A. Irvine
 */
public class A009587 extends EgfSequence {

  /** Construct the sequence. */
  public A009587() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh(sin(sin(x)))")));
  }
}
