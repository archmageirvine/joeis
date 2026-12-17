package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012979 arcsinh(arctan(x)+sin(x))=2*x-11/3!*x^3+433/5!*x^5-48001/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012979 extends EgfSequence {

  /** Construct the sequence. */
  public A012979() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh((atan(x)+sin(x)))")));
  }
}
