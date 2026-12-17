package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013177 tan(arctanh(x)+arctan(x))=2*x+16/3!*x^3+560/5!*x^5+42880/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013177 extends EgfSequence {

  /** Construct the sequence. */
  public A013177() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan((atanh(x)+atan(x)))")));
  }
}
