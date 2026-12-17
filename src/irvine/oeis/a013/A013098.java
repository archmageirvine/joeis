package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013098 tanh(arcsinh(x)+tan(x)) = 2*x-15/3!*x^3+457/5!*x^5-30289/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013098 extends EgfSequence {

  /** Construct the sequence. */
  public A013098() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh((asinh(x)+tan(x)))")));
  }
}
