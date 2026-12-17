package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012742 Expansion of e.g.f. arctan(arctanh(x)*cos(x)) (odd powers only).
 * @author Sean A. Irvine
 */
public class A012742 extends EgfSequence {

  /** Construct the sequence. */
  public A012742() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan((atanh(x)*cos(x)))")));
  }
}
