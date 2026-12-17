package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012999 arcsin(arctan(x)+tan(x))=2*x+8/3!*x^3+328/5!*x^5+31712/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012999 extends EgfSequence {

  /** Construct the sequence. */
  public A012999() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin((atan(x)+tan(x)))")));
  }
}
