package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012136 Expansion of e.g.f. tan(arcsin(arctanh(x))) (odd powers only).
 * @author Sean A. Irvine
 */
public class A012136 extends EgfSequence {

  /** Construct the sequence. */
  public A012136() {
    super(1, 2, SQ.integrate(SeriesParser.parse("tan(asin(atanh(x)))")));
  }
}
