package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013431 E.g.f.: -arcsin(arcsin(x) - arctanh(x)) (odd powers only).
 * @author Sean A. Irvine
 */
public class A013431 extends EgfSequence {

  /** Construct the sequence. */
  public A013431() {
    super(1, 2, SQ.integrate(SeriesParser.parse("asin((atanh(x)-asin(x)))")));
  }
}
