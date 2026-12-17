package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012495 Expansion of e.g.f. arcsinh(sin(x)) (odd powers only).
 * @author Sean A. Irvine
 */
public class A012495 extends EgfSequence {

  /** Construct the sequence. */
  public A012495() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh(sin(x))")));
  }
}
