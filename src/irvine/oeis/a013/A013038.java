package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013038 sinh(sinh(x)+arcsin(x))=2*x+10/3!*x^3+122/5!*x^5+2874/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013038 extends EgfSequence {

  /** Construct the sequence. */
  public A013038() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh((sinh(x)+asin(x)))")));
  }
}
