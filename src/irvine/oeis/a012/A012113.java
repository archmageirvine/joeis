package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012113 Expansion of e.g.f. tan(arcsin(arcsinh(x))) (odd powers only).
 * @author Sean A. Irvine
 */
public class A012113 extends EgfSequence {

  /** Construct the sequence. */
  public A012113() {
    super(1, 2, SQ.integrate(SeriesParser.parse("tan(asin(asinh(x)))")));
  }
}
