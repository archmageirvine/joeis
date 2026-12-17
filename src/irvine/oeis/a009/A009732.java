package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009732 Expansion of tan(x)*cosh(sin(x)) (odd powers only).
 * @author Sean A. Irvine
 */
public class A009732 extends EgfSequence {

  /** Construct the sequence. */
  public A009732() {
    super(1, 2, SQ.integrate(SeriesParser.parse("cosh(sin(x))*tan(x)")));
  }
}
