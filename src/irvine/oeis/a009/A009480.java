package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009480 E.g.f. sin(sin(x))/cosh(x) (odd powers only).
 * @author Sean A. Irvine
 */
public class A009480 extends EgfSequence {

  /** Construct the sequence. */
  public A009480() {
    super(1, 2, SQ.integrate(SeriesParser.parse("sin(sin(x))/cosh(x)")));
  }
}
