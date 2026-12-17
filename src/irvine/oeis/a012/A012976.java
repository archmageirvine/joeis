package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012976 arctan(arctan(x)+sin(x))=2*x-19/3!*x^3+1033/5!*x^5-139921/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012976 extends EgfSequence {

  /** Construct the sequence. */
  public A012976() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan((atan(x)+sin(x)))")));
  }
}
