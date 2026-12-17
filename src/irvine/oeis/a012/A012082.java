package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012082 tanh(arcsin(tan(x)))=x+1/3!*x^3+1/5!*x^5+1/7!*x^7+7681/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012082 extends EgfSequence {

  /** Construct the sequence. */
  public A012082() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh(asin(tan(x)))")));
  }
}
