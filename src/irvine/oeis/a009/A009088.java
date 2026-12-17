package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009088 Expansion of e.g.f. x*cos(tanh(x)), odd powers only.
 * @author Sean A. Irvine
 */
public class A009088 extends EgfSequence {

  /** Construct the sequence. */
  public A009088() {
    super(0, 2, SQ.diff(SeriesParser.parse("x*cos(tanh(x))")));
  }
}
