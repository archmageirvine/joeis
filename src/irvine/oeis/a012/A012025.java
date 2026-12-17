package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012025 E.g.f. arcsinh(sin(arctan(x))) = arcsinh(x/(1+x^2)^(1/2)) (odd powers only).
 * @author Sean A. Irvine
 */
public class A012025 extends EgfSequence {

  /** Construct the sequence. */
  public A012025() {
    super(1, 2, SQ.integrate(SeriesParser.parse("asinh(sin(atan(x)))")));
  }
}
