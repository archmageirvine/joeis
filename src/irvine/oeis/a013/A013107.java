package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013107 arctan(arcsinh(x)+arctan(x))=2*x-19/3!*x^3+1041/5!*x^5-141489/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013107 extends EgfSequence {

  /** Construct the sequence. */
  public A013107() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan((asinh(x)+atan(x)))")));
  }
}
