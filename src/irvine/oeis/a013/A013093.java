package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013093 arcsin(arcsinh(x)+tan(x))=2*x+9/3!*x^3+353/5!*x^5+36127/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013093 extends EgfSequence {

  /** Construct the sequence. */
  public A013093() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin((asinh(x)+tan(x)))")));
  }
}
