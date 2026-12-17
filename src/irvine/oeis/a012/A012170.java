package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012170 arcsin(tan(tanh(x)))=x+1/3!*x^3+1/5!*x^5+169/7!*x^7+5857/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012170 extends EgfSequence {

  /** Construct the sequence. */
  public A012170() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin(tan(tanh(x)))")));
  }
}
