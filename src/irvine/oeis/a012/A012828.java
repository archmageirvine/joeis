package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012828 arcsinh(sec(x)*arcsinh(x))=x+1/3!*x^3+13/5!*x^5-163/7!*x^7+12409/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012828 extends EgfSequence {

  /** Construct the sequence. */
  public A012828() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh((sec(x)*asinh(x)))")));
  }
}
