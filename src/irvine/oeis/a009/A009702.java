package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009702 Expansion of tan(tan(x))/cosh(x) (odd powers only).
 * @author Sean A. Irvine
 */
public class A009702 extends EgfSequence {

  /** Construct the sequence. */
  public A009702() {
    super(1, 2, SQ.integrate(SeriesParser.parse("tan(tan(x))/cosh(x)")));
  }
}
