package irvine.oeis.a120;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A120419 E.g.f. A(x) satisfies A(x) = (1 + (Integral A(x) dx)^2 / 2)^2.
 * @author Georg Fischer
 */
public class A120419 extends EgfSequence {

  /** Construct the sequence. */
  public A120419() {
    super(0, 2, SQ.diff(SQ.reversion(SQ.integrate(SeriesParser.parse("1/(1+x^2/2)^2")))));
  }
}
