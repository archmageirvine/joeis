package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012011 Expansion of e.g.f. arcsinh(sin(sin(x))), odd powers only.
 * @author Sean A. Irvine
 */
public class A012011 extends EgfSequence {

  /** Construct the sequence. */
  public A012011() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh(sin(sin(x)))")));
  }
}
