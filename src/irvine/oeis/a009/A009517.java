package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009517 Expansion of sin(tan(x)/cosh(x)).
 * @author Sean A. Irvine
 */
public class A009517 extends EgfSequence {

  /** Construct the sequence. */
  public A009517() {
    super(1, 2, SQ.integrate(SeriesParser.parse("sin((tan(x)/cosh(x)))")));
  }
}
