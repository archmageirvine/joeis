package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013086 arcsin(arcsinh(x)+arcsin(x))=2*x+8/3!*x^3+306/5!*x^5+30312/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013086 extends EgfSequence {

  /** Construct the sequence. */
  public A013086() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin((asinh(x)+asin(x)))")));
  }
}
