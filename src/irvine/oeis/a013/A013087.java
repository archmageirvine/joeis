package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013087 tan(arcsinh(x)+arcsin(x))=2*x+16/3!*x^3+530/5!*x^5+37840/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013087 extends EgfSequence {

  /** Construct the sequence. */
  public A013087() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan((asinh(x)+asin(x)))")));
  }
}
