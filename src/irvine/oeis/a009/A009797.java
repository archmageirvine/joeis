package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009797 Expansion of tanh(sin(x))/cos(x) (odd powers only).
 * @author Sean A. Irvine
 */
public class A009797 extends EgfSequence {

  /** Construct the sequence. */
  public A009797() {
    super(1, 2, SQ.integrate(SeriesParser.parse("tanh(sin(x))/cos(x)")));
  }
}
