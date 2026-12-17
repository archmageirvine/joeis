package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012124 arcsin(arcsin(tanh(x)))=x+4/5!*x^5+24/7!*x^7+1744/9!*x^9+61504/11!*x^11...
 * @author Sean A. Irvine
 */
public class A012124 extends EgfSequence {

  /** Construct the sequence. */
  public A012124() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin(asin(tanh(x)))")));
  }
}
