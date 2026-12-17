package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012791 Expansion of e.g.f.: arctanh(sec(x)*arcsin(x)) (odd powers).
 * @author Sean A. Irvine
 */
public class A012791 extends EgfSequence {

  /** Construct the sequence. */
  public A012791() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh((sec(x)*asin(x)))")));
  }
}
