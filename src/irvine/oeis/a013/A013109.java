package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013109 arcsinh(arcsinh(x)+arctan(x))=2*x-11/3!*x^3+441/5!*x^5-48897/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013109 extends EgfSequence {

  /** Construct the sequence. */
  public A013109() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh((asinh(x)+atan(x)))")));
  }
}
