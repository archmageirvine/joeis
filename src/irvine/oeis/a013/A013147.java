package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013147 arcsinh(tanh(x)+arctan(x))=2*x-12/3!*x^3+488/5!*x^5-55552/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013147 extends EgfSequence {

  /** Construct the sequence. */
  public A013147() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh((tanh(x)+atan(x)))")));
  }
}
