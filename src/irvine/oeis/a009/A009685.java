package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009685 Expansion of e.g.f. tan(sinh(x)*cos(x)), odd powers only.
 * @author Sean A. Irvine
 */
public class A009685 extends EgfSequence {

  /** Construct the sequence. */
  public A009685() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan((sinh(x)*cos(x)))")));
  }
}
