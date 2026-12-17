package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012803 arcsin(sec(x)*arctan(x))=x+2/3!*x^3+48/5!*x^5+1080/7!*x^7+112000/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012803 extends EgfSequence {

  /** Construct the sequence. */
  public A012803() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin((sec(x)*atan(x)))")));
  }
}
