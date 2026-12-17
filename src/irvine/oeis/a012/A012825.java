package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012825 Expansion of e.g.f. of arctan(sec(x)*arcsinh(x)) (odd coefficients only).
 * @author Sean A. Irvine
 */
public class A012825 extends EgfSequence {

  /** Construct the sequence. */
  public A012825() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan((sec(x)*asinh(x)))")));
  }
}
