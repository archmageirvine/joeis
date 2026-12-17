package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012235 E.g.f.: arcsinh(arctan(arctanh(x)))=x-1/3!*x^3+17/5!*x^5-281/7!*x^7+24257/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012235 extends EgfSequence {

  /** Construct the sequence. */
  public A012235() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh(atan(atanh(x)))")));
  }
}
