package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012021 Expansion of e.g.f.: tan(sin(arctan(x))) (odd powers only).
 * @author Sean A. Irvine
 */
public class A012021 extends EgfSequence {

  /** Construct the sequence. */
  public A012021() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan(sin(atan(x)))")));
  }
}
