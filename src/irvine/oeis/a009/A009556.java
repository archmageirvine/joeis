package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009556 Expansion of e.g.f. sin(x)/cos(tanh(x)) (odd powers only).
 * @author Sean A. Irvine
 */
public class A009556 extends EgfSequence {

  /** Construct the sequence. */
  public A009556() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin(x)/cos(tanh(x))")));
  }
}
