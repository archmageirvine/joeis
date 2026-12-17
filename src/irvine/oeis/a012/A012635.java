package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012635 sin(arcsinh(x)*cos(x))=x-5/3!*x^3+65/5!*x^5-2221/7!*x^7+119873/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012635 extends EgfSequence {

  /** Construct the sequence. */
  public A012635() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin((asinh(x)*cos(x)))")));
  }
}
