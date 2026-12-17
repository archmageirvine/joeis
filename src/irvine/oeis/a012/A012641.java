package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012641 tanh(arcsinh(x)*cos(x))=x-6/3!*x^3+120/5!*x^5-6216/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012641 extends EgfSequence {

  /** Construct the sequence. */
  public A012641() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh((asinh(x)*cos(x)))")));
  }
}
