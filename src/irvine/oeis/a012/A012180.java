package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012180 tanh(tan(arctanh(x)))=x+2/3!*x^3+16/5!*x^5+48/7!*x^7-29696/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012180 extends EgfSequence {

  /** Construct the sequence. */
  public A012180() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh(tan(atanh(x)))")));
  }
}
