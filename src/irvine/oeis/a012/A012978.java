package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012978 sinh(arctan(x)+sin(x))=2*x+5/3!*x^3-63/5!*x^5+1087/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012978 extends EgfSequence {

  /** Construct the sequence. */
  public A012978() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh((atan(x)+sin(x)))")));
  }
}
