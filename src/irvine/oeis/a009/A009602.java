package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009602 Expansion of e.g.f. sinh(tan(sin(x))) (odd powers only).
 * @author Sean A. Irvine
 */
public class A009602 extends EgfSequence {

  /** Construct the sequence. */
  public A009602() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh(tan(sin(x)))")));
  }
}
