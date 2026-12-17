package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012026 Expansion of e.g.f. tanh(sin(arctan(x))) = tanh(x/sqrt(1+x^2)) (odd powers only).
 * @author Sean A. Irvine
 */
public class A012026 extends EgfSequence {

  /** Construct the sequence. */
  public A012026() {
    super(1, 2, SQ.integrate(SeriesParser.parse("tanh(sin(atan(x)))")));
  }
}
