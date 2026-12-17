package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012106 tanh(arcsin(sinh(x)))=x-4/5!*x^5+80/7!*x^7+5456/9!*x^9+511360/11!*x^11...
 * @author Sean A. Irvine
 */
public class A012106 extends EgfSequence {

  /** Construct the sequence. */
  public A012106() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh(asin(sinh(x)))")));
  }
}
