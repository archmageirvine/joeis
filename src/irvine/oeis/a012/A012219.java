package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012219 arctanh(arctan(arcsinh(x)))=x-1/3!*x^3+17/5!*x^5-617/7!*x^7+44417/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012219 extends EgfSequence {

  /** Construct the sequence. */
  public A012219() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh(atan(asinh(x)))")));
  }
}
