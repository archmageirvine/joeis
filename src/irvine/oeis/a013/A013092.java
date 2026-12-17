package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013092 sin(arcsinh(x)+tan(x))=2*x-7/3!*x^3+17/5!*x^5-1761/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013092 extends EgfSequence {

  /** Construct the sequence. */
  public A013092() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin((asinh(x)+tan(x)))")));
  }
}
