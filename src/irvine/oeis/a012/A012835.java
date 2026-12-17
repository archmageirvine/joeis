package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012835 arctan(sec(x)*tanh(x))=x-1/3!*x^3+25/5!*x^5-761/7!*x^7+42065/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012835 extends EgfSequence {

  /** Construct the sequence. */
  public A012835() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan((sec(x)*tanh(x)))")));
  }
}
