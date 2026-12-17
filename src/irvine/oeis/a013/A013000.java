package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013000 arctan(arctan(x)+tan(x))=2*x-16/3!*x^3+808/5!*x^5-99328/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013000 extends EgfSequence {

  /** Construct the sequence. */
  public A013000() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan((atan(x)+tan(x)))")));
  }
}
