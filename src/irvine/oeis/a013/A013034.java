package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013034 arcsin(sinh(x)+arcsin(x))=2*x+10/3!*x^3+378/5!*x^5+40506/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013034 extends EgfSequence {

  /** Construct the sequence. */
  public A013034() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin((sinh(x)+asin(x)))")));
  }
}
