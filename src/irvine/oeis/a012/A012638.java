package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012638 arctan(arcsinh(x)*cos(x))=x-6/3!*x^3+128/5!*x^5-7784/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012638 extends EgfSequence {

  /** Construct the sequence. */
  public A012638() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan((asinh(x)*cos(x)))")));
  }
}
