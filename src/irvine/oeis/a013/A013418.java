package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013418 tan(arcsin(x)-arcsinh(x)) = 2/3!*x^3+450/7!*x^7+4480/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013418 extends EgfSequence {

  /** Construct the sequence. */
  public A013418() {
    super(1, 2, SQ.integrate(SeriesParser.parse("tan((asin(x)-asinh(x)))")));
  }
}
