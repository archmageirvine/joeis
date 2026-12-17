package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013104 sin(arcsinh(x)+arctan(x))=2*x-11/3!*x^3+185/5!*x^5-6785/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013104 extends EgfSequence {

  /** Construct the sequence. */
  public A013104() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin((asinh(x)+atan(x)))")));
  }
}
