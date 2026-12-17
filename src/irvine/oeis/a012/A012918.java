package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012918 arcsinh(arcsin(x)+sin(x))=2*x-8/3!*x^3+298/5!*x^5-29416/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012918 extends EgfSequence {

  /** Construct the sequence. */
  public A012918() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh((asin(x)+sin(x)))")));
  }
}
