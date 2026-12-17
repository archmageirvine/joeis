package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012476 arcsinh(cos(x)*sin(x))=x-5/3!*x^3+65/5!*x^5-3005/7!*x^7+278465/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012476 extends EgfSequence {

  /** Construct the sequence. */
  public A012476() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh((cos(x)*sin(x)))")));
  }
}
