package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013111 arctanh(arcsinh(x)+arctan(x))=2*x+13/3!*x^3+561/5!*x^5+58959/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013111 extends EgfSequence {

  /** Construct the sequence. */
  public A013111() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh((asinh(x)+atan(x)))")));
  }
}
