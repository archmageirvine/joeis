package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013143 tan(tanh(x)+arctan(x))=2*x+12/3!*x^3+232/5!*x^5+9184/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013143 extends EgfSequence {

  /** Construct the sequence. */
  public A013143() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan((tanh(x)+atan(x)))")));
  }
}
