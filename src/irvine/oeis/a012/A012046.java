package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012046 arctan(sin(tanh(x)))=x-5/3!*x^3+121/5!*x^5-7013/7!*x^7+752785/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012046 extends EgfSequence {

  /** Construct the sequence. */
  public A012046() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan(sin(tanh(x)))")));
  }
}
