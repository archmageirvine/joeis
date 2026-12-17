package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012142 Expansion of e.g.f. arctanh(arcsin(arctanh(x))), odd powers only.
 * @author Sean A. Irvine
 */
public class A012142 extends EgfSequence {

  /** Construct the sequence. */
  public A012142() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh(asin(atanh(x)))")));
  }
}
