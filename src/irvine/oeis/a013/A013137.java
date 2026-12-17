package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013137 arctan(tanh(x)+tan(x))=2*x-16/3!*x^3+800/5!*x^5-97536/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013137 extends EgfSequence {

  /** Construct the sequence. */
  public A013137() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan((tanh(x)+tan(x)))")));
  }
}
