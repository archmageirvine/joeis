package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013435 E.g.f.: arcsinh(arctanh(x) - arcsin(x)) (odd powers only).
 * @author Sean A. Irvine
 */
public class A013435 extends EgfSequence {

  /** Construct the sequence. */
  public A013435() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh((atanh(x)-asin(x)))")));
  }
}
