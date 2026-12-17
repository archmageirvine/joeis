package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013097 arcsinh(arcsinh(x)+tan(x))=2*x-7/3!*x^3+273/5!*x^5-25953/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013097 extends EgfSequence {

  /** Construct the sequence. */
  public A013097() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh((asinh(x)+tan(x)))")));
  }
}
