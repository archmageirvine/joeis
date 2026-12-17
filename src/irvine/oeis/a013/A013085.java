package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013085 sin(arcsinh(x)+arcsin(x))=2*x-8/3!*x^3+50/5!*x^5-1640/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013085 extends EgfSequence {

  /** Construct the sequence. */
  public A013085() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin((asinh(x)+asin(x)))")));
  }
}
