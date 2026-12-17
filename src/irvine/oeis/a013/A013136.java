package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013136 tan(tanh(x)+tan(x))=2*x+16/3!*x^3+544/5!*x^5+40192/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013136 extends EgfSequence {

  /** Construct the sequence. */
  public A013136() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan((tanh(x)+tan(x)))")));
  }
}
