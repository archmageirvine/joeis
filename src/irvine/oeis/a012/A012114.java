package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012114 Expansion of e.g.f. arctan(arcsin(arcsinh(x))), odd powers only.
 * @author Sean A. Irvine
 */
public class A012114 extends EgfSequence {

  /** Construct the sequence. */
  public A012114() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan(asin(asinh(x)))")));
  }
}
