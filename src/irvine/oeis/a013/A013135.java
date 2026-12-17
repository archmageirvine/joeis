package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013135 arcsin(tanh(x)+tan(x))=2*x+8/3!*x^3+320/5!*x^5+31488/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013135 extends EgfSequence {

  /** Construct the sequence. */
  public A013135() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin((tanh(x)+tan(x)))")));
  }
}
