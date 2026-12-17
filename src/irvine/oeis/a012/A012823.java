package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012823 Expansion of e.g.f. arcsin(sec(x)*arcsinh(x)) (odd powers only).
 * @author Sean A. Irvine
 */
public class A012823 extends EgfSequence {

  /** Construct the sequence. */
  public A012823() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin((sec(x)*asinh(x)))")));
  }
}
