package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012690 arcsinh(tanh(x)*cos(x))=x-6/3!*x^3+100/5!*x^5-5096/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012690 extends EgfSequence {

  /** Construct the sequence. */
  public A012690() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh((tanh(x)*cos(x)))")));
  }
}
