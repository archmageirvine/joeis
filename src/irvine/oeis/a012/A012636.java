package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012636 arcsin(arcsinh(x)*cos(x))=x-3/3!*x^3-7/5!*x^5+133/7!*x^7+21233/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012636 extends EgfSequence {

  /** Construct the sequence. */
  public A012636() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin((asinh(x)*cos(x)))")));
  }
}
