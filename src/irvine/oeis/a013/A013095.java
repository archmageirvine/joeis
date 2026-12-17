package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013095 arctan(arcsinh(x)+tan(x))=2*x-15/3!*x^3+713/5!*x^5-83153/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013095 extends EgfSequence {

  /** Construct the sequence. */
  public A013095() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan((asinh(x)+tan(x)))")));
  }
}
