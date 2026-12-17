package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012504 tanh(cos(x)*arctan(x))=x-7/3!*x^3+165/5!*x^5-9931/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012504 extends EgfSequence {

  /** Construct the sequence. */
  public A012504() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh((cos(x)*atan(x)))")));
  }
}
