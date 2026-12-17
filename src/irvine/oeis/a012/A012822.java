package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012822 sin(sec(x)*arcsinh(x))=x+1/3!*x^3+5/5!*x^5-499/7!*x^7-12055/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012822 extends EgfSequence {

  /** Construct the sequence. */
  public A012822() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin((sec(x)*asinh(x)))")));
  }
}
