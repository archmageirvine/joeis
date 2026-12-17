package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009488 E.g.f. sin(sinh(sin(x))) (odd powers only).
 * @author Sean A. Irvine
 */
public class A009488 extends EgfSequence {

  /** Construct the sequence. */
  public A009488() {
    super(1, 2, SQ.integrate(SeriesParser.parse("sin(sinh(sin(x)))")));
  }
}
