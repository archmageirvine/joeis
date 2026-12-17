package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013110 tanh(arcsinh(x)+arctan(x))=2*x-19/3!*x^3+785/5!*x^5-70705/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013110 extends EgfSequence {

  /** Construct the sequence. */
  public A013110() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh((asinh(x)+atan(x)))")));
  }
}
