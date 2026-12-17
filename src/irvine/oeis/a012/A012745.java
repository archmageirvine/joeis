package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012745 Expansion of e.g.f. arcsinh(arctanh(x)*cos(x)).
 * @author Sean A. Irvine
 */
public class A012745 extends EgfSequence {

  /** Construct the sequence. */
  public A012745() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh((atanh(x)*cos(x)))")));
  }
}
