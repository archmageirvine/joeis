package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013146 sinh(tanh(x)+arctan(x))=2*x+4/3!*x^3-88/5!*x^5+2496/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013146 extends EgfSequence {

  /** Construct the sequence. */
  public A013146() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh((tanh(x)+atan(x)))")));
  }
}
