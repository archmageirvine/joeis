package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012991 arcsinh(arctan(x)+arcsin(x))=2*x-9/3!*x^3+361/5!*x^5-37247/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012991 extends EgfSequence {

  /** Construct the sequence. */
  public A012991() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh((atan(x)+asin(x)))")));
  }
}
