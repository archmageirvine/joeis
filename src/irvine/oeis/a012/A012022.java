package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012022 Expansion of e.g.f.: arctan(sin(arctan(x))) (odd powers only).
 * @author Sean A. Irvine
 */
public class A012022 extends EgfSequence {

  /** Construct the sequence. */
  public A012022() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan(sin(atan(x)))")));
  }
}
