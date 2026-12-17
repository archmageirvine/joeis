package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012797 arcsinh(sec(x)*tan(x))=x+4/3!*x^3+20/5!*x^5-296/7!*x^7-13360/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012797 extends EgfSequence {

  /** Construct the sequence. */
  public A012797() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh((sec(x)*tan(x)))")));
  }
}
