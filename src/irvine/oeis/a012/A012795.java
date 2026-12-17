package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012795 arcsin(sec(x)*tan(x))=x+6/3!*x^3+120/5!*x^5+6216/7!*x^7+652800/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012795 extends EgfSequence {

  /** Construct the sequence. */
  public A012795() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin((sec(x)*tan(x)))")));
  }
}
