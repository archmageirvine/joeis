package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009559 Expansion of e.g.f. sin(x)/cosh(tan(x)) (odd powers only).
 * @author Sean A. Irvine
 */
public class A009559 extends EgfSequence {

  /** Construct the sequence. */
  public A009559() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin(x)/cosh(tan(x))")));
  }
}
