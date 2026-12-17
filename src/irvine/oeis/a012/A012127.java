package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012127 sinh(arcsin(tanh(x)))=x-4/5!*x^5+80/7!*x^7-2224/9!*x^9+88960/11!*x^11...
 * @author Sean A. Irvine
 */
public class A012127 extends EgfSequence {

  /** Construct the sequence. */
  public A012127() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh(asin(tanh(x)))")));
  }
}
