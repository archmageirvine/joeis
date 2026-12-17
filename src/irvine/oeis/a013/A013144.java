package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013144 arctan(tanh(x)+arctan(x))=2*x-20/3!*x^3+1128/5!*x^5-158112/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013144 extends EgfSequence {

  /** Construct the sequence. */
  public A013144() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan((tanh(x)+atan(x)))")));
  }
}
