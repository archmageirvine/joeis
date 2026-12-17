package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013083 arcsin(arcsinh(x)+sin(x))=2*x+6/3!*x^3+218/5!*x^5+19894/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013083 extends EgfSequence {

  /** Construct the sequence. */
  public A013083() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin((asinh(x)+sin(x)))")));
  }
}
