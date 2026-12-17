package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012998 sin(arctan(x)+tan(x))=2*x-8/3!*x^3+72/5!*x^5-3936/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012998 extends EgfSequence {

  /** Construct the sequence. */
  public A012998() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin((atan(x)+tan(x)))")));
  }
}
