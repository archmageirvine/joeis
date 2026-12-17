package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013130 arcsin(tanh(x)+sin(x))=2*x+5/3!*x^3+185/5!*x^5+16095/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013130 extends EgfSequence {

  /** Construct the sequence. */
  public A013130() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin((tanh(x)+sin(x)))")));
  }
}
